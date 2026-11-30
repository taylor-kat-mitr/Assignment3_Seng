//FR-08
package model;

import java.time.LocalDate;
import java.util.Map;

public class ClientManagement {

    // Checks whether a string contains non-whitespace characters.
    private static boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    // Finds an owner or tenant using their person ID.
    public static Client findClient(
            RealEstateCompany company, String personID) {

        if (company == null || !hasText(personID)) {
            return null;
        }

        String id = personID.trim();

        if (company.owners != null && company.owners.containsKey(id)) {
            return company.owners.get(id);
        }

        if (company.tenants != null && company.tenants.containsKey(id)) {
            return company.tenants.get(id);
        }

        return null;
    }

    // Returns client information as a String.
    // This method does not print anything.
    public static String displayClient(
            RealEstateCompany company, String personID) {

        Client client = findClient(company, personID);

        if (client == null) {
            return "Client was not found in the active registry.";
        }

        String result = "";

        result += "Person ID: " + client.getPersonId() + "\n";
        result += "First Name: " + client.getFirstName() + "\n";
        result += "Last Name: " + client.getLastName() + "\n";
        result += "Address: " + client.getPrimaryAddress() + "\n";
        result += "Phone: " + client.getPhoneNumber() + "\n";
        result += "Email: " + client.getEmailAddress() + "\n";

        if (client instanceof PropertyOwner owner) {
            result += "Client Type: Property Owner\n";
            result += "Bank Account: " + owner.getBankAccountNo() + "\n";
            result += "Tax ID: " + owner.getTaxID() + "\n";
            result += "Payout Method: "+ owner.getPreferredPayoutMethod() + "\n";
            result += "Commission Rate: "+ owner.getCommissionAgreementRate() + "\n";

        } else if (client instanceof Tenant tenant) {
            result += "Client Type: Tenant\n";
            result += "Employment Status: "+ tenant.getEmploymentStatus() + "\n";
            result += "Credit Rating: "+ tenant.getCreditRatingScore() + "\n";
            result += "Emergency Contact: "+ tenant.getEmergencyContact() + "\n";
        }

        return result;
    }

    // Converts the project's custom Date object to LocalDate.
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

    // Determines whether a rental agreement is still active.
    private static boolean isAgreementActive(
            RentalAgreement agreement) {

        if (agreement == null) {
            return false;
        }

        LocalDate endDate = convertDate(
                agreement.getContractEndDate()
        );

        // An agreement without an end date is treated as active.
        if (endDate == null) {
            return true;
        }

        return !endDate.isBefore(LocalDate.now());
    }

<<<<<<< HEAD
    // Modifies an existing client's information.
    // Null parameters mean that the existing value should remain unchanged.
    public static String modifyClient(
            RealEstateCompany company,
            String clientID,
            String firstName,
            String lastName,
            String primaryAddress,
            String phoneNumber,
            String emailAddress,
            String bankAccountNo,
            String taxID,
            String preferredPayoutMethod,
            Double commissionAgreementRate,
            String employmentStatus,
            Integer creditRating,
            String emergencyContact) {
=======
    public static String modifyClient(RealEstateCompany company, String clientID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, double commissionAgreementRate, String employmentStatus, Integer creditRating, String emergencyContact) {
        Client client = findClient(company, clientID);
>>>>>>> 3615912bf2b49feb23390f948a813bab4416ba8d

        if (company == null) {
            return "Invalid company.";
        }

        if (!hasText(clientID)) {
            return "Invalid client ID.";
        }

        Client client = findClient(company, clientID);

        if (client == null) {
            return "Client not found.";
        }

        // Validate shared fields before modifying anything.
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
            return "Invalid email address.";
        }

        // Validate owner-specific fields.
        if (client instanceof PropertyOwner) {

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

        // Validate tenant-specific fields.
        } else if (client instanceof Tenant) {

            if (isBlankIfProvided(emergencyContact)) {
                return "Emergency contact cannot be empty.";
            }

            if (creditRating != null && creditRating < 0) {
                return "Credit rating cannot be negative";
            }

            if (employmentStatus != null) {
                if (!hasText(employmentStatus)) {
                    return "Employment status cannot be empty.";
                }

                try {
                    EmploymentStatus.valueOf(
                            employmentStatus.trim().toUpperCase()
                    );
                } catch (IllegalArgumentException e) {
                    return "Invalid employment status.";
                }
            }
        if (bankAccountNo != null || taxID != null || preferredPayoutMethod != null) {
            return "Owner-specific fields cannot be applied to a tenant";
        }

        // All validation has passed. Apply the changes now.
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

<<<<<<< HEAD
            if (commissionAgreementRate != null) {
=======
            if (Double.isFinite(commissionAgreementRate)) {
                try {
                    double rate = commissionAgreementRate;

                    if (!Double.isFinite(rate)|| rate < 0 || rate > 100) {
                        return "Commission rate must be between 0 and 100.";
                    }
                }catch(NumberFormatException e){
                    return "Invalid commission rate.";
                }
>>>>>>> 3615912bf2b49feb23390f948a813bab4416ba8d
                owner.setCommissionAgreementRate(commissionAgreementRate);
            }

        } else if (client instanceof Tenant tenant) {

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

        if (company.auditLog != null) {
            company.auditLog.add("Client " + client.getPersonId()+ " information modified.");
        }

        return "Client " + client.getPersonId()+ " information updated successfully.";
    }

    // Deletes a client after checking ownership and rental obligations.
    public static String deleteClient(
            RealEstateCompany company,
            String clientID,
            boolean confirmed) {

        if (company == null || !hasText(clientID)) {
            return "Invalid company or client ID.";
        }

        if (company.owners == null || company.tenants == null) {
            return "Client records are unavailable.";
        }

        String id = clientID.trim();

        PropertyOwner owner = company.owners.get(id);
        Tenant tenant = company.tenants.get(id);

        if (owner == null && tenant == null) {
            return "Client not found.";
        }

        if (!confirmed) {
            return "Client deletion cancelled.";
        }

        // An owner cannot be deleted while they own properties.
        if (owner != null && ownerStillOwnsProperty(company, owner)) {
            return "Cannot delete owner. They still own properties.";
        }

        // A tenant cannot be deleted while they have an active agreement.
        if (tenant != null && tenantHasActiveRental(company, tenant)) {
            return "Cannot delete tenant. They still have an active rental agreement.";
        }
        //itirates trhrough all clients
        Client deletedClient = owner != null ? owner : tenant;

        // Archive the client before removing them from the active registry.
        if (company.archivedClients != null) {
            company.archivedClients.put(id, deletedClient);
        }

        if (owner != null) {
            company.owners.remove(id);
        }

        if (tenant != null) {
            company.tenants.remove(id);
        }

        if (company.auditLog != null) {
            company.auditLog.add("Client " + id + " deleted from active registry.");
        }

        return "Client " + id + " deleted successfully.";
    }

    // Checks whether a field was supplied but contains only whitespace.
    private static boolean isBlankIfProvided(String value) {
        return value != null && value.trim().isEmpty();
    }

    // Checks whether the tenant has an active rental agreement.
    private static boolean tenantHasActiveRental(
            RealEstateCompany company, Tenant tenant) {

        if (company.rentalAgreements == null) {
            return false;
        }

        for (RentalAgreement agreement : company.rentalAgreements.values()) {

            if (agreement == null) {
                continue;
            }

            if (tenant.getPersonId().equals(agreement.getTenantID())
                    && isAgreementActive(agreement)) {
                return true;
            }
        }

        return false;
    }

    // Checks all property records to determine whether an owner
    // still owns a house or an apartment.
    private static boolean ownerStillOwnsProperty(
            RealEstateCompany company, PropertyOwner owner) {

        String ownerID = owner.getPersonId();

        // Check the owner's own house records.
        if (owner.getHouses() != null && !owner.getHouses().isEmpty()) {
            return true;
        }

        // Check the owner's own building records.
        if (owner.getBuildings() != null) {
            for (Building building : owner.getBuildings().values()) {

                if (building != null && building.getApartments() != null && !building.getApartments().isEmpty()) {
                    return true;
                }
            }
        }

        // Check the company's property registry.
        if (company.properties != null) {
            for (Property property : company.properties.values()) {

                if (property instanceof House house
                        && ownerID.equals(house.getOwnerID())) {
                    return true;
                }

                if (property instanceof Apartment apartment && ownerID.equals(apartment.getOwnerID())) {
                    return true;
                }
            }
        }

        // Check the company's house registry.
        if (company.houses != null) {
            for (House house : company.houses.values()) {

                if (house != null && ownerID.equals(house.getOwnerID())) {
                    return true;
                }
            }
        }

        // Check apartments inside every company building.
        if (company.buildings != null) {
            for (Building building : company.buildings.values()) {

                if (building == null || building.getApartments() == null) {
                    continue;
                }

                for (Apartment apartment : building.getApartments().values()) {

                    if (apartment != null && ownerID.equals(apartment.getOwnerID())) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}
