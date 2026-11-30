//FR-08

package model;

import java.time.LocalDate;
import java.util.Map;

// the name of this file is wrong that's why this class definition does not work
public class ClientManagement{

    private static boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
    
    private static LocalDate convertDate(Date date) {
        if (date == null) {
            return null;
        }

        return LocalDate.of(
            date.getYear(),
            date.getMonth(),
            date.getDay()
        );
    }

    private static boolean isAgreementActive(
            RentalAgreement agreement) {

        if (agreement == null) {
            return false;
        }

        LocalDate endDate = convertDate(
            agreement.getContractEndDate()
        );

        if (endDate == null) {
            return true;
        }

        return !endDate.isBefore(LocalDate.now());
    }

    public static String modifyClient(RealEstateCompany company, String clientID, String firstName, String lastName, String address, String phone, String email, String bankAccount, String taxID, String payoutMethod, String commissionRate, String employment, Integer creditRating, String emergencyContact) {
        if (company == null || !hasText(clientID)) {
            return "Invalid company or client ID.";
        }

        if (company.owners == null || company.tenants == null) {
            return "Client records are unavailable.";
        }

        PropertyOwner owner = company.owners.get(clientID);
        Tenant tenant = company.tenants.get(clientID);

        if (owner == null && tenant == null) {
            return "Client not found.";
        }

        Client client = (owner != null) ? owner : tenant;

        for (PropertyOwner other : company.owners.values()) {

            if (other != null && !clientID.equals(other.getPersonId()) && other.getEmailAddress() != null && other.getEmailAddress().equalsIgnoreCase(email)) {
                return "Email address is already in use.";
            }
        }

        for (Tenant other : company.tenants.values()) {

                if (other != null && !clientID.equals(other.getPersonId()) && other.getEmailAddress() != null && other.getEmailAddress().equalsIgnoreCase(email)) {
                    return "Email address is already in use.";
                }
        }

        EmploymentStatus newEmployment = null;

        if (tenant != null && hasText(employment)) {

            try {
                newEmployment = EmploymentStatus.valueOf(employment.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                return "Invalid employment status.";
            }
        }

        if (creditRating != null&& (creditRating < 0 || creditRating > 100)) {

            return "Credit rating must be between 0 and 100.";
        }

        if (hasText(firstName)) {
            client.setFirstName(firstName);
        }

        if (hasText(lastName)) {
            client.setLastName(lastName);
        }

        if (hasText(address)) {
            client.setPrimaryAddress(address);
        }

        if (hasText(phone)) {
            client.setPhoneNumber(phone);
        }

        if (hasText(email)) {
            client.setEmailAddress(email);
        }

        if (owner != null) {

            if (hasText(bankAccount)) {
                owner.setBankAccountNo(bankAccount);
            }

            if (hasText(taxID)) {
                owner.setTaxID(taxID);
            }

            if (hasText(payoutMethod)) {
                owner.setPreferredPayoutMethod(payoutMethod);
            }

            if (hasText(commissionRate)) {
                try {
                    double rate = Double.parseDouble(commissionRate);

                    if (!Double.isFinite(rate)|| rate < 0 || rate > 100) {
                        return "Commission rate must be between 0 and 100.";
                    }
                }catch(NumberFormatException e){
                    return "Invalid commission rate.";
                }

                owner.setCommissionAgreementRate(commissionRate);
            }
        }

        if (tenant != null) {

            if (newEmployment != null) {
                tenant.setEmploymentStatus(newEmployment);
            }

            if (creditRating != null) {
                tenant.setCreditRatingScore(creditRating);
            }

            if (hasText(emergencyContact)) {
                tenant.setEmergencyContact(emergencyContact);
            }
        }

        return "Client information updated successfully";
    
    }

    public static String deleteClient(RealEstateCompany company, String clientID, boolean confirmed){
        if (company == null || !hasText(clientID)) {
            return "Invalid company or client ID.";
        }

        if (company.owners == null || company.tenants == null) {
            return "Client records are unavailable.";
        }

        PropertyOwner owner = company.owners.get(clientID);
        Tenant tenant = company.tenants.get(clientID);

        if (owner == null && tenant == null) {
            return "Client not found.";
        }

        if(!confirmed){
            return "Client deletion cancelled";
        }

        if(owner != null){
            boolean ownsHouses = owner.getHouses() != null && !owner.getHouses().isEmpty();
            boolean ownsBuildings = owner.getBuildings() != null && !owner.getBuildings().isEmpty();

            if(ownsHouses == true || ownsBuildings == true){
                return "Can not delete owner. They still own properties";
            }
            //company.owners.remove(clientID);
        
        if (company.houses != null) {
                for (House house : company.houses.values()) {
                    if (house != null && clientID.equals(house.getOwnerID())) {
                        return "Cannot delete owner. They still own properties.";
                }
            }
        }
        if (company.buildings != null) {
                for (Building building : company.buildings.values()) {
                    if (building.getApartments() == null) {
                        continue;
                    }

                    for (Apartment apartment : building.getApartments().values()) {
                        if (clientID.equals(apartment.getOwnerID())) {
                            return "Cannot delete owner. They still own properties.";
                        }
                    }
                }     
            }   
            company.owners.remove(clientID);
        }
        
        if (tenant != null) {

            Map<String, RentalAgreement> agreements = company.getRentalAgreement();

            if (agreements != null) {
                for (RentalAgreement agreement : agreements.values()) {
                    if (agreement != null && clientID.equals(agreement.getTenantID()) && isAgreementActive(agreement)) {
                        return "Can not delete tenant. They still have an active rental agreement";
                    }
                }
            }
            company.tenants.remove(clientID);
        }

        return "Client deleted successfully.";
    }

}
