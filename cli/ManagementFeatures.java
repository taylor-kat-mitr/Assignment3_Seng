package cli;

import model.*;

public class ManagementFeatures{
    //helps to search for the apartment or house in format houseID or BuildingName#UnitNumber
    private static Property findProperty(RealEstateCompany company, String propertyID){
        if(company.houses.containsKey(propertyID)){
            return company.houses.get(propertyID);
        }
        for(Building building : company.buildings.values()){
            if (building.getApartments() ==null){continue;}

            for(Apartment apartment : building.getApartments().values()){

                String apartmentID = apartment.getBuildingName() + "#" + apartment.getUnitNumber();

                if(apartmentID.equalsIgnoreCase(propertyID)){
                    return apartment;
                }
            }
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
    private static String getPropertyZone(Property property){
        if(property instanceof House house && house.getZoneID() != null){
            return house.getZoneID().getZoneID();
        }
        if(property instanceof Apartment apartment && apartment.getCityZone() != null){
            return apartment.getCityZone().getZoneID();
        }
        return "UNKOWN";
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
    public static void transactionReport(RealEstateCompany company){
        System.out.println("***Transaction Report***");
        //gets through each agreemet and prints it
        for(RentalAgreement agreement : company.getRentalAgreement().values()){
            System.out.println("Tenant ID: " + agreement.getTenantID());
            System.out.println("Rent: " + agreement.getAgreedMonthlyRent());
            System.out.println("***");
        }
    }
//FR-07
//estimated rent = property area * zone rate
    public static double estimateRentAndManagementCosts(Property propperty){
        CityZone zone = getCityZone(property);

        if(zone == null){
            System.out.println("Property has no city zone");
            return 0;
        }
        double estimatedRent = getArea(property) * zone.getRentRateperSquareMeter();

        System.out.println("Property ID: " + getPropertyID(property));
        System.out.println("Estimated Monthly Rent: $" + estimatedRent);

        return estimatedRent;
    }

//FR-08
    public static modifyDeleteClient(){
        System.out.println("***Modify/Delete Client***");
        System.out.println("Enter client ID: ");
        String clientID = scanner.nextLine();
        //find client
        PropertyOwner owner = company.owners.get(clientID);
        Tenant tenant = company.tenants.get(clientID);

        if(owner == null && tenant == null){
            System.out.println("Client not found");
            return;
        }
        //*** */
        //display the info of the current client
        System.out.println("Client Information");
        System.out.println("ID: " + client.getPersonID());
        System.out.println("Name: " + cliemt.getFirstName() + " " + client.getLastName());
        System.out.println("Address: " + client.getPrimaryAddress());
        System.out.println("Phone number: " + client.getPhoneNumber());
        System.out.println("Email: " + client.getEmailAddress());

        System.out.println("Please input the number of what you want ton do with the client");
        System.out.println("1. Modify");
        System.out.println("2. Delete");
        String choice = scanner.nextLine();
        //switch(1)modify (tenant / owner separatky)
        if(choice.equals("1")){
            System.out.println("Leave empty field to keep its current information");
            System.out.println("New First Name: ");
            String firstName = scanner.nextLine();
            if(!firstName.isEmpty()){
                client.setFirstName(firstName);
            }

            System.out.println("New Last Name: ");
            String lasttName = scanner.nextLine();
            if(!lastName.isEmpty()){
                client.setLastName(lastName);
            }

            System.out.println("New Address: ");
            String address = scanner.nextLine();
            if(!address.isEmpty()){
                client.setPrimaryAddress(address);
            }

            System.out.println("New phone number: ");
            String phone = scanner.nextLine();
            if(!phone.isEmpty()){
                client.setPhoneNumber(phone);
            }

            System.out.println("New email: ");
            String email = scanner.nextLine();
            if(!email.isEmpty()){
                client.setEmailAddress(email);
            }
            //if == owner than do the owner fileds else do the tenant fields
        }
        //switch(2)delete
    }
//FR-09
    public static modifyDeleteProperty()
}



//notes
// 1. ask user for information
// 2. find the object (look in companys maps) (i am thinking hashmaps)
// 3.check if the object exists
// 4.modify/delete/display/calculate
// 5.display the result
