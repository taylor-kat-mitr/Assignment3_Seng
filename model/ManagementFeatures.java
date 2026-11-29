package model;

public class ManagementFeatures{
    //helps to search for the apartment or house in format houseID or BuildingName#UnitNumber
    private static Property findProperty(RealEstateCompany company, String propertyID){
        if(company == null || propertyID == null){
            return null;
        }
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
    private static boolean hasText(String value){
        return value != null && !value.isBlank();
    }
    private static LocalDate convertDate(Date date){
        return LocalDate.of(date.getYear(), date.getMonth(), date.getDay());
    }
    private static boolean 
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
        System.out.println("***Transaction Report***");
        //gets through each agreemet and prints it
        for(RentalAgreement agreement : company.getRentalAgreement().values()){
            System.out.println("Tenant ID: " + agreement.getTenantID());
            System.out.println("Rent: " + agreement.getAgreedMonthlyRent());
            System.out.println("***");
        }



        if(company == null){
            return "Company information is unavailable";
        }
        StringBuilder report = new StringBuilder();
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



        if(property == null){
            throw new IllegalArgumentException("Property can not be null");
        }
        CityZone zone = getCityZone(property);
        if(zone == null){
            throw new IllegalArgumentException("Property has no city zone");
        }
        return getArea(property) * zone.getRentRatePerSquareMeter
    }

//FR-08
    public static modifyDeleteClient(){
        System.out.println("***Modify/Delete Client***");
        System.out.println("Enter client ID: ");
        String clientID = scanner.nextLine().trim();
        //find client
        PropertyOwner owner = company.owners.get(clientID);
        Tenant tenant = company.tenants.get(clientID);

        if(owner == null && tenant == null){
            System.out.println("Client not found");
            return;
        }
        Client client;

        if(owner != null){
            client = owner;
        }else{
            client = tenant;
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
            String firstName = scanner.nextLine().trim();
            if(!firstName.isEmpty()){
                client.setFirstName(firstName);
            }

            System.out.println("New Last Name: ");
            String lasttName = scanner.nextLine().trim();
            if(!lastName.isEmpty()){
                client.setLastName(lastName);
            }

            System.out.println("New Address: ");
            String address = scanner.nextLine().trim();
            if(!address.isEmpty()){
                client.setPrimaryAddress(address);
            }

            System.out.println("New phone number: ");
            String phone = scanner.nextLine().trim();
            if(!phone.isEmpty()){
                client.setPhoneNumber(phone);
            }

            System.out.println("New email: ");
            String email = scanner.nextLine().trim();
            if(!email.isEmpty()){
                client.setEmailAddress(email);
            }
            //if == owner than do the owner fileds else do the tenant fields
            if(owner != null){
                System.out.println("New bank account number: ");
                String bank = scanner.nextLine().trim();
                if(!bank.isEmpty()){
                    client.setBankAccountNo(bank);
                }

                System.out.println("New tax ID: ");
                String tax = scanner.nextLine().trim();
                if(!tax.isEmpty()){
                    client.setTaxID(tax);
                }

                System.out.println("New preferred paying method: ");
                String paying = scanner.nextLine().trim();
                if(!paying.isEmpty()){
                    client.setPreferredPayotMethod(paying);
                }

                System.out.println("New commission agreement rate: ");
                String commission = scanner.nextLine().trim();
                if(!commission.isEmpty()){
                    client.setCommissionAgreementRate(commission);
                }
            }
            if (tenant != null){
                System.out.println("New employment status: ");
                String employment = scanner.nextLine().trim();
                if(!employment.isEmpty()){
                    try{
                    tenant.setEmploymentStatus(EmploymentStatus.valueOf(employment.toUpperCase()));
                    }catch(IllegalArgumentException e){
                        System.out.println("Invalid Employment status. keeping the previous value");
                    }
                }

                System.out.println("New credit rating score: ");
                String credit = scanner.nextLine().trim();
                if(!credit.isEmpty()){
                    try{
                    tenant.setCreditRatingScore(Ineger.parseInt(credit));
                    }catch(NumberFormatException e){
                        System.out.println("Invalid number. keeping the previous value");
                    }
                }

                System.out.println("New emergency contact: ");
                String contact = scanner.nextLine().trim();
                if(!contact.isEmpty()){
                    tenant.setEmergencyContact(contact);
                }
            }//end tenant
            System.out.println("Client information updated successfully");
        //switch(2)DELETE CLIENT
        }else if(choice.equals("2")){
            System.out.println("Are you sure that you want to delete this client? (Y/N) ");
                String confirmation = scanner.nextLine().trim();
                if(!confirmation.equalsIgnoreCase("Y")){
                    System.out.println("Deleting cancelled");
                    return;
                }

                if(owner != null){
                    boolean ownsHouses = (owner.getHouses() != null && !owner.getHouses().isEmpty());

                    boolean ownsBuildings = (owner.getBuildings() != null && !owner.getBuildings().isEmpty());

                    if(ownsHouses || ownsBuildings){
                        System.out.println("Can not delete this owner. They still own properties");
                        return;
                    }
                    //if owners are empty - delete
                    company.owners.remove(clientID);
                }//owner != null
                if(tenant != null){
                    //check for active agreement is needed?
                    for(RentalAgreement agreement : company.getRentalAgreement().values()){
                        if(agreement.getTenantID().equals(clientID) && ){
                            System.out.println("Can not delete this tenant. they have an active rental agreement");
                            return;
                        }
                    }
                    company.tenants.remove(clientID);
                }
            System.out.println("Client deleted successfully");
        }//end choice 2
        else{
            System.out.println("Invalid option");
        }

    }
//FR-09
    public static modifyDeleteProperty(RealEstateCompany company){

    }
}



//notes
// 1. ask user for information
// 2. find the object (look in companys maps) (i am thinking hashmaps)
// 3.check if the object exists
// 4.modify/delete/display/calculate
// 5.display the result
