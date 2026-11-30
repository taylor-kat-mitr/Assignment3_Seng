//FR-08

package model;

import java.time.LocalDate;
import java.util.Map;

// the name of this file is wrong that's why this class definition does not work
public class ClientManagement{

    private static boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
    public static Client findClient(RealEstateCompany company, String personID){
        if(company == null || personID == null || personID.trim().isEmpty()){return null;}

        String id = personID.trim();

        if (company.owners != null && company.owners.containsKey(id)) {
            return company.owners.get(id);
        }
        if (company.tenants != null && company.tenants.containsKey(id)) {
            return company.tenants.get(id);
        }
        return null;
    }
    public static String displayClient(RealEstateCompany company, String personID){
        Client client = findClient(company, personID);

        if(client == null){
            return "Client was not found in the active registry";
        }

        String result ="";
        result += "Personn ID: " + client.getPersonId() + "\n";  
        result +="First Name: " + client.getFirstName() + "\n";
        result +="Last Name: " + client.getLastName() + "\n";
        result +="Address: " + client.getPrimaryAddress() + "\n";
        result += "Phone: " + client.getPhoneNumber()+ "\n";
        result +="Email: " + client.getEmailAddress() + "\n";

        if (client instanceof PropertyOwner owner) {
            result += "Client Type: Property Owner\n";
            result +="Bank Account: " + owner.getBankAccountNo() + "\n";
            result += "Tax ID: " + owner.getTaxID() + "\n";
            result += "Payout Method: "+ owner.getPreferredPayoutMethod() + "\n";
            result += "Commission Rate: " + owner.getCommissionAgreementRate() +"\n";
        }else if (client instanceof Tenant tenant) {
            result += "Client Type: Tenant\n";
            result += "Employment Status: " + tenant.getEmploymentStatus() + "\n";
            result += "Credit Rating: " + tenant.getCreditRatingScore() + "\n";
            result += "Emergency Contact: " + tenant.getEmergencyContact() + "\n";
        }
        return result;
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

    public static String modifyClient(RealEstateCompany company, String clientID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, double commissionAgreementRate, String employmentStatus, Integer creditRating, String emergencyContact) {
        Client client = findClient(company, clientID);

        if (company == null){
            return "Invalid company.";
        } 
        if(client == null) {
            return "Invalid client ID.";
        }

        if (company.owners == null || company.tenants == null) {
            return "Client records are unavailable.";
        }

        if (isBlankIfProvided(firstName)) {
            return "First name cannot be empty.";
        }

        if (isBlankIfProvided(lastName)) {
            return "Last name cannot be empty.";
        }

        if (isBlankIfProvided(primaryAddress)) {
            return "Address cannot be empty.";
        }

        if (isBlankIfProvided(phoneNumber)) {
            return "Phone number cannot be empty.";
        }

        if (isBlankIfProvided(emailAddress)) {
            return "Email address cannot be empty.";
        }

        if (emailAddress != null) {
            String email = emailAddress.trim();
        }

        if(client instanceof PropertyOwner){
            if (isBlankIfProvided(bankAccountNo)) {
                return "Bank account number cannot be empty.";
            }

            if (isBlankIfProvided(taxID)) {
                return "Tax ID cannot be empty.";
            }
            if (isBlankIfProvided(preferredPayoutMethod)) {
                return "Preferred payout method cannot be empty.";
            }

            if (((!Double.isFinite(commissionAgreementRate)) || commissionAgreementRate < 0 || commissionAgreementRate > 1)) {
                return "Commission rate must be between 0 and 1.";
            }
            if(employmentStatus != null || emergencyContact != null) {
                return "Tenant-specific fields cannot be applied to a property owner";
            }
        }else if(client instanceof Tenant){
            if (isBlankIfProvided(emergencyContact)) {
                return "Emergency contact cannot be empty.";
            }

            if (creditRating != null && creditRating < 0) {
                return "Credit rating cannot be negative";
            }
            if (employmentStatus != null) {
                try {
                    EmploymentStatus.valueOf(employmentStatus.trim().toUpperCase());
                }catch(IllegalArgumentException e){
                    return "Invalid employment status";
                }
            }
        if (bankAccountNo != null || taxID != null || preferredPayoutMethod != null) {
            return "Owner-specific fields cannot be applied to a tenant";
        }
    }else{
        return "Wrong client type";
    }
        if (firstName != null) {
            client.setFirstName(firstName.trim());
        }

        if (lastName != null) {
            client.setLastName(lastName.trim());
        }

        if (primaryAddress != null) {
            client.setPrimaryAddress(primaryAddress.trim());
        }

        if (phoneNumber != null) {
            client.setPhoneNumber(phoneNumber.trim());
        }

        if (emailAddress != null) {
            client.setEmailAddress(emailAddress.trim());
        }

        if (client instanceof PropertyOwner owner) {
            if (bankAccountNo != null) {
                owner.setBankAccountNo(bankAccountNo.trim());
            }

            if (taxID != null) {
                owner.setTaxID(taxID.trim());
            }

            if (preferredPayoutMethod != null) {
                owner.setPreferredPayoutMethod(preferredPayoutMethod.trim());
            }

            if (Double.isFinite(commissionAgreementRate)) {
                try {
                    double rate = commissionAgreementRate;

                    if (!Double.isFinite(rate)|| rate < 0 || rate > 100) {
                        return "Commission rate must be between 0 and 100.";
                    }
                }catch(NumberFormatException e){
                    return "Invalid commission rate.";
                }
                owner.setCommissionAgreementRate(commissionAgreementRate);
            }
        }else if(client instanceof Tenant tenant) {
            if (employmentStatus != null) {
                tenant.setEmploymentStatus(EmploymentStatus.valueOf(employmentStatus.trim().toUpperCase()));
            }

            if (creditRating != null) {
                tenant.setCreditRatingScore(creditRating);
            }

            if (emergencyContact != null) {
                tenant.setEmergencyContact(emergencyContact.trim());
            }
        }

        return "Client " + client.getPersonId() + " information updated successfully";
    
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

    private static boolean isBlankIfProvided(String value) {
        return value != null && value.trim().isEmpty();
    }

    private static boolean tenantHasActiveRental(RealEstateCompany company, Tenant tenant){
        if (company.rentalAgreements == null) {
            return false;
        }

        LocalDate today = LocalDate.now();

        for(RentalAgreement agreement : company.rentalAgreements.values()) {
            if (agreement == null || !tenant.getPersonId().equals(agreement.getTenantID())){
                continue;
            }

            Date endDate = agreement.getContractEndDate();

            if(endDate == null){
                return true;
            }

            LocalDate end = LocalDate.of(endDate.getYear(), endDate.getMonth(), endDate.getDay());

            if(!end.isBefore(today)){
                return true;
            }
        }
        return false;
    }

    private static boolean ownerStillOwnsProperty(RealEstateCompany company, PropertyOwner owner){
        if (owner.getHouses() != null && !owner.getHouses().isEmpty()) {
            return true;
        }
        if (owner.getBuildings() != null) {
            for (Building building : owner.getBuildings().values()) {
                if (building != null
                        && building.getApartments() != null
                        && !building.getApartments().isEmpty()) {
                    return true;
                }
            }
        }
        if (company.properties != null) {
            for (Property property : company.properties.values()) {
                if (property instanceof House house
                        && owner.getPersonId().equals(house.getOwnerID())) {
                    return true;
                }

                if (property instanceof Apartment apartment
                        && owner.getPersonId().equals(
                                apartment.getOwnerID())) {
                    return true;
                }
            }
        }
        if (company.houses != null) {
            for (House house : company.houses.values()) {
                if (owner.getPersonId().equals(house.getOwnerID())) {
                    return true;
                }
            }
        }

        if (company.buildings != null) {
            for (Building building : company.buildings.values()) {
                if (building == null || building.getApartments() == null) {
                    continue;
                }
                for (Apartment apartment
                        : building.getApartments().values()) {
                    if (owner.getPersonId().equals(
                            apartment.getOwnerID())) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}
