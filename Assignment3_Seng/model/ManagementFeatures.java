package model;

import java.time.LocalDate;
import java.util.Map;

public class ManagementFeatures{
    //helps to search for the apartment or house in format houseID or BuildingName#UnitNumber
    private static Property findProperty(RealEstateCompany company, String propertyID){
        if(company == null || propertyID == null){
            return null;
        }
        if(company.houses != null && company.houses.containsKey(propertyID)){
            return company.houses.get(propertyID);
        }
        if(company.buildings != null && propertyID.contains("#")){
            String[] parts = propertyID.split("#", 2);

            if (parts.length == 2) {
                Building building = company.buildings.get(parts[0]);

                if (building != null && building.getApartments() != null) {
                    return building.getApartments().get(parts[1]);
                }
            }
            // for(Building building : company.buildings.values()){
            //     if (building.getApartments() ==null){continue;}

            //     for(Apartment apartment : building.getApartments().values()){

            //         String apartmentID = apartment.getBuildingName() + "#" + apartment.getUnitNumber();

            //         if(apartmentID.equalsIgnoreCase(propertyID)){
            //             return apartment;
            //         }
            //     }
            // }
        }
        
        return null;   
    }

    private static String getPropertyID(Property property){
        if(property instanceof House house){
            return house.getHouseID();
        }
        if(property instanceof Apartment apartment){
            return apartment.getBuildingName() + "#" + apartment.getUnitNumber();
        }
        return "UNKNOWN";
    }
    private static CityZone getCityZone(Property property){
        if(property instanceof House house){
            return house.getZoneID();
        }
        if(property instanceof Apartment apartment){
            return apartment.getCityZone();
        }
        return null;
    }
    private static int getArea(Property property){
        if(property instanceof House house){
            return house.getSquareMetersArea();
        }
        if(property instanceof Apartment apartment){
            return apartment.getSquareMetersArea();
        }
        return 0;
    }
    private static boolean hasText(String value){
        return value != null && !value.isBlank();
    }
    private static LocalDate convertDate(Date date){
        if(date == null){
            return null;
        }
        return LocalDate.of(date.getYear(), date.getMonth(), date.getDay());
    }

    private static boolean isAgreementActive(RentalAgreement agreement){
        if(agreement == null){
            return false;
        }
        LocalDate endDate = convertDate(agreement.getContractEndDate());

        if(endDate == null){
            return true;
        }
        return !endDate.isBefore(LocalDate.now());
    } 
    private static void removeFromProperties(RealEstateCompany company, Property property){
        if(company.properties == null || property == null){
            return;
        }
        String propertyID = null;
        for(Map.Entry<String, Property> entry : company.properties.entrySet()) {
            if(entry.getValue() == property){
                propertyID = entry.getKey();
                break;
            }
        }
        if(propertyID != null){
            company.properties.remove(propertyID);
        }
    }

    private static int getRooms(Property property){
        if(property instanceof House house){
            return house.getTotalRooms();
        }
        if(property instanceof Apartment apartment){
            return apartment.getTotalRooms();
        }
        return 0;
    }
    private static int getBathrooms(Property property){
        if(property instanceof House house){
            return house.getTotalBathrooms();
        }
        if(property instanceof Apartment apartment){
            return apartment.getTotalBathrooms();
        }
        return 0;
    }
    private static int getBaseRent(Property property){
        if(property instanceof House house){
            return house.getBaseRentPrice();
        }
        if(property instanceof Apartment apartment){
            return apartment.getBaseRentPrice();
        }
        return 0;
    }
    private static PropertyType getPropertyType(Property property){
        if(property instanceof House house){
            return PropertyType.HOUSE;
        }
        if(property instanceof Apartment apartment){
            return PropertyType.APARTMENT;
        }
        return null;
    }
    //private static boolean confirm(){}

//FR-06
//this is a base output for next layering
//display info about previous rental and sale transactions
//ex. all rental/sale transactions, transactions with particular owner X, transactions in range [a, b]
    public static String transactionReport(RealEstateCompany company){
        if(company == null){
            return "Company information is unavailable";
        }
        StringBuilder report = new StringBuilder();

        report.append("***Transaction Report***");

        Map<String, RentalAgreement> agreements = company.getRentalAgreement();

        if (agreements == null || agreements.isEmpty()) {
            report.append("No rental transactions have been recorded.\n");
        } else {
            report.append("Rental transactions: ").append(agreements.size()).append("\n\n");

            for(Map.Entry<String, RentalAgreement> entry : agreements.entrySet()){
                RentalAgreement agreement =entry.getValue();

                if(agreement == null){continue;}
                report.append("Agreement ID: ").append(entry.getKey()).append("\n");
                
                //note from diego
                //instead of seeing if the agreement status is active you need to get the property from the agreement and check its status
                //update I think I fixed it it just needs agreement passed as an argument
                report.append("Tenant ID : ").append(agreement.getTenantID()).append("\n");
                report.append("Contract End Date : ").append(agreement.getContractEndDate()).append("\n");
                report.append("Status : ").append(isAgreementActive(agreement) ? "Active" : "Expired").append("\n");
                report.append("//////////////");
                //removed a bunch because got hesistant if it supposed to be here or in main
            }
        }
        report.append("\n Sales are not included cause the company does not currently store completed sales in a sales collection.\n");
        report.append("***");
        return report.toString();
    }
//FR-07
//estimated rent = property area * zone rate
    public static double estimateRentAndManagementCosts(Property property){
        if(property == null){
            throw new IllegalArgumentException("Property can not be null");
        }
        CityZone zone = getCityZone(property);
        if(zone == null){
            throw new IllegalArgumentException("Property has no city zone");
        }
        int area = getArea(property);
        if(area <= 0){
            throw new IllegalArgumentException("Property can not less than zero");
        }
        return getArea(property) * zone.getRentRatePerSquareMeter();
    }

//FR-08
    public static String modifyClient(RealEstateCompany company, String clientID, String firstName, String lastName, String address, String phone, String email, String bankAccount, String taxID, String payoutMethod, String commissionRate, String employment, Integer creditRating, String emergencyContact){
        
        if(company == null || !hasText(clientID)){
            return "Invalid company or client ID";
        }

        PropertyOwner owner = company.owners.get(clientID);
        Tenant tenant = company.tenants.get(clientID);

        if(owner == null && tenant == null){
            return "Client not found";
        }
        //it's 2 am and it;s a miracle it works. check after having sleep time
        Client client = (owner != null) ? owner : tenant;

        // if(owner != null){
        //     client = owner;
        // }else{
        //     client = tenant;
        // }

        if(hasText(email)){
            if(!email.contains("@") || !email.contains(".")){
                return "Invalid email address";
            }

            for(PropertyOwner other : company.owners.values()){
                if(!other.getPersonId().equals(clientID) && other.getEmailAddress().equalsIgnoreCase(email)){
                    return "Email address is already in use";
                }
            }

            for(Tenant other : company.tenants.values()){
                if(!other.getPersonId().equals(clientID) && other.getEmailAddress().equalsIgnoreCase(email)){
                    return "Email address is already in use";
                }
            }
        }

        EmploymentStatus newEmployment = null;
        if(tenant != null && hasText(employment)){
            try{
                newEmployment = EmploymentStatus.valueOf(employment.toUpperCase());
            }catch(IllegalArgumentException e){
                return "Invalid employment status";
            }
        }
        if (creditRating != null && (creditRating < 0 || creditRating > 100)) {
            return "Credit rating must be between 0 and 100.";
        }

        if(hasText(firstName)){
            client.setFirstName(firstName);
        }
        if(hasText(lastName)){
            client.setLastName(lastName);
        }

        if(hasText(address)){
            client.setPrimaryAddress(address);
        }

        if(hasText(phone)){
            client.setPhoneNumber(phone);
        }
        if(hasText(email)){
            client.setEmailAddress(email);
        }
            //if == owner than do the owner fileds else do the tenant fields
            if(owner != null){
                // Clients do not have bankAccountNo, taxID, or payoutMethod only PropertyOwners do
                if(hasText(bankAccount)){
                    owner.setBankAccountNo(bankAccount);
                }

                if(hasText(taxID)){
                    owner.setTaxID(taxID);
                }

                if(hasText(payoutMethod)){
                    owner.setPreferredPayoutMethod(payoutMethod);
                }

                if(hasText(commissionRate)){
                    owner.setCommissionAgreementRate(commissionRate);
                }
            }
            if (tenant != null){
                if(newEmployment != null){
                    tenant.setEmploymentStatus(newEmployment);
                }

                if(creditRating != null){
                    if(creditRating < 0){
                        return "Credit rating can not be negative";
                    }
                    tenant.setCreditRatingScore(creditRating);
                }

                if(hasText(emergencyContact)){
                    tenant.setEmergencyContact(emergencyContact);
                }
            }//end tenant
            return "Client information updated successfully";
    }
    public static String deleteClient(RealEstateCompany company, String clientID, boolean confirmed){
        if (company == null || !hasText(clientID)) {
            return "Invalid company or client ID.";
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
        }
        if (company.houses != null) {
                for (House house : company.houses.values()) {
                    if (clientID.equals(house.getOwnerID())) {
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
                company.owners.remove(clientID);
            }   
            
        
        if (tenant != null) {
            if(company.getRentalAgreement() != null){
                for(RentalAgreement agreement : company.getRentalAgreement().values()){
                    if(clientID.equals(agreement.getTenantID()) && isAgreementActive(agreement)){
                        return "Can not delete tenant. They still have an active rental agreement";
                    }
                }
            company.tenants.remove(clientID);
            }
        }
        return "Client deleted successfully"; 
    }


//FR-09
    public static String modifyProperty(RealEstateCompany company, String propertyID, String streetAddress, String zoneID, Integer constructionYear, Integer squareMetersArea, Integer totalFloors, Integer totalRooms, Integer totalBathrooms, Integer baseRentPrice, Integer floorNumber){
        if (company == null || !hasText(propertyID)) {
            return "Invalid company or property ID.";
        }

        Property property = findProperty(company, propertyID);

        if(property == null){
            return "Property not found";
        }

        CityZone newZone = null;

        if(hasText(zoneID)){
            newZone = company.zoneIDs.get(zoneID);

            if(newZone == null){
                return "City zone not found";
            }
        }
        if (squareMetersArea != null && squareMetersArea <= 0) {
            return "Area must be greater than zero.";
        }
        if (totalRooms != null && totalRooms <= 0) {
            return "Number of rooms must be greater than zero.";
        }
        if (totalBathrooms != null && totalBathrooms < 0) {
            return "Number of bathrooms can not be negative.";
        }
         if (baseRentPrice != null && baseRentPrice < 0) {
            return "Base rent cannot be negative.";
        }

        if(property instanceof House house){
            if(constructionYear != null){
                house.setConstructionYear(constructionYear);
            }
            if(totalFloors != null){
                if(totalFloors <= 0){
                    return "Number of floors must be greater than zero";
                }
                house.setTotalFloors(totalFloors);
            }
            if(newZone != null){
                house.setZoneID(newZone);
            }
            if(squareMetersArea != null){
                house.setSquareMetersArea(squareMetersArea);
            }
            if(totalRooms != null){
                house.setTotalRooms(totalRooms);
            }
            if(totalBathrooms != null){
                house.setTotalBathrooms(totalBathrooms);
            }
            if(baseRentPrice != null){
                house.setBaseRentPrice(baseRentPrice);
            }
        }
        else if(property instanceof Apartment apartment){
            if(floorNumber != null) {
                if(floorNumber < 0){
                    return "Floor number can not be negative";
                }
                apartment.setFloorNumber(floorNumber);
            }
            if(newZone != null){
                apartment.setCityZone(newZone);
            }
            if(squareMetersArea != null){
                apartment.setSquareMetersArea(squareMetersArea);
            }
            if(totalRooms != null){
                apartment.setTotalRooms(totalRooms);
            }
            if(totalBathrooms != null){
                apartment.setTotalBathrooms(totalBathrooms);
            }
            if(baseRentPrice != null){
                apartment.setBaseRentPrice(baseRentPrice);
            }
        }
        if(hasText(streetAddress)){
            property.setStreetAddress(streetAddress);
        }
        return "Property information updated successfully";
    }
    public static String deleteProperty(RealEstateCompany company, String propertyID, boolean confirmed){
        if (company == null || !hasText(propertyID)){
            return "Invalid company or property ID";
        }
        Property property = findProperty(company, propertyID);

        if(property == null){
            return "Property not found";
        }
        if(!confirmed){
            return "Property deletion cancelled";
        }

        if(property.getPropertyStatus() == PropertyStatus.RENTED || property.getPropertyStatus() == PropertyStatus.SOLD){
            return "Can not delete a rented or sold property";
        }

        if(property instanceof House house){
            company.houses.remove(house.getHouseID());

            for(PropertyOwner owner : company.owners.values()){
                if(owner.getHouses() != null){
                    owner.getHouses().remove(house.getHouseID());
                }
            }
        }
        else if(property instanceof Apartment apartment){
            String buildingName = apartment.getBuildingName();
            Building building = company.buildings.get(buildingName);

            if (building != null && building.getApartments() != null) {
                building.getApartments().remove(apartment.getUnitNumber());
                if(building.getApartments().isEmpty()){
                    company.buildings.remove(buildingName);

                    for(PropertyOwner owner : company.owners.values()){
                        if(owner.getBuildings() != null){
                            owner.getBuildings().remove(buildingName);
                        }
                    }
                }
            }
            // for(Building building : company.buildings.values()){
            //     if(building.getApartments() != null) {
            //         building.getApartments().remove(apartment.getUnitNumber());
            //     }
            // }
        }
    removeFromProperties(company, property);

    return "Property deleted successfully";
    }
}



//notes
// 1. ask user for information
// 2. find the object (look in companys maps) (i am thinking hashmaps)
// 3.check if the object exists
// 4.modify/delete/display/calculate
// 5.display the result
