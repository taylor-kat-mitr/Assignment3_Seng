package cli;

import model.*;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Map;
import java.util.HashMap;

public class MainMenu {

    public static RealEstateCompany company;
    private static Scanner input = new Scanner(System.in);
    

    public static void main(String[] args) {
        InputHelper inputHelper = new InputHelper();
        company = new RealEstateCompany("RealEstateCompany");
        System.out.println("initialized");
        initializeZoneIDs(company);
        initializeOwners(company);
        initializeTenants(company);
        initializeProperties(company);
        initializeRentalAgreements(company);
        initializeHouses(company);
        initializeBuildingsAndApartments(company);
        //initializeOwners(company);

        int option;

        do {
            displayMenu();

            option = readInteger("Select an option: ");

            switch (option) {
                case 1:
                    // registerClient
                    registerClientInputForm(inputHelper, company);
                    break;
                case 2:
                    registerPropertyInputForm(inputHelper, company);
                    break;

                case 3:
                    propertyRentalInputForm(inputHelper, company);
                    break;

                case 4:
                    propertySaleInputForm(inputHelper, company);
                    break;
                case 5:
                    System.out.println("call method here");
                    break;
                case 6:
                    System.out.println("call method here");
                    break;
                case 7:
                    System.out.println("call method here");
                    break;
                case 8:
                    FR8(inputHelper, company);
                    break;
                case 9:
                    FR9(inputHelper, company);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("====== Invalid option - Please try again ======");
                    break;
            }
            System.out.println("Press Enter to continue...");
            input.nextLine();

        } while (option != 0);
        input.close();
    }

    private static void displayMenu() {
        clearScreen();
        System.out.println("\n=== Realestate Company ===");
        System.out.println("1. Register Client");
        System.out.println("2. Register Property");
        System.out.println("3. Property Rental");
        System.out.println("4. Property Sale");
        System.out.println("5. Property Consultation & Reports");
        System.out.println("6. Transactions Report");
        System.out.println("7. Estimate Rent & Management Costs");
        System.out.println("8. Modify/Delete Client");
        System.out.println("9. Modify/Delete Property");
        System.out.println("0. Exit");
    }

    private static void registerClientInputForm(InputHelper input, RealEstateCompany company) {
        System.out.println("\n--- Select Stakeholder Role ---");
        System.out.println("1. Register owner");
        System.out.println("2. Register tenant");
        System.out.println("0. Exit");

        InputHelper inputHelper = new InputHelper();
        int option = -1;
        do{
            option = readInteger("select an option: ");
            
            switch (option){
                case 1: 
                    registerOwnerInputForm(inputHelper, company);
                    break;
                case 2:
                    registerTenantInputForm(inputHelper, company);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
            }
        }while (option <=0 );
    }

    private static void registerOwnerInputForm(InputHelper input, RealEstateCompany EstateCompany){
        //prints out requests for values user needs to enter to be able to register owner
        int option;
        registerClient currentRegisterClient = null;
        

        System.out.println("\n--- Register Owner ---");
        String personID = input.readNonBlank("Person ID: ");
        String firstName = input.readNonBlank("First Name: ");
        String lastName = input.readNonBlank("Last Name: ");
        String primaryAddress = input.readNonBlank("Primary Address: ");
        String phoneNumber = input.readNonBlank("Phone Number: ");
        String emailAddress = input.readNonBlank("Email Address: ");
        String bankAccountNo = input.readNonBlank("Bank Account No.: ");
        String taxID = input.readNonBlank("Tax ID: ");
        String preferredPayoutMethod = input.readNonBlank("Preferred Payout Method: ");
        double commissionAgreementRate = input.readDouble("Commission Agreement Rate: ", 0, 1);

        try {
            //calls verifyFields withing the EstateCompanyClass
            currentRegisterClient = company.registerClient(personID, firstName, lastName, primaryAddress, phoneNumber, 
                emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
            System.out.println("=====> Fields entered successfully");
            System.out.println("=====> personID verified as unique");
        } catch (IllegalArgumentException ex) {
            System.out.println("Could not register owner: " + ex.getMessage());
        }
        //register client after fields verified
        
        System.out.println("\n--- Confirm Owner Registration? ---");
        System.out.println("1. Yes");
        System.out.println("2. No");
        option = readInteger("Select an option: ");
        
        switch(option){
            case 1:
                break;
            case 2:
                return;
        }

        company.registerClient(currentRegisterClient, personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
        System.out.println("=====> Owner registered successfully");
    }
    private static void registerTenantInputForm(InputHelper input, RealEstateCompany EstateCompany){
        //Scanner scanner = new Scanner(System.in);
        registerClient currentRegisterClient = null;
        EmploymentStatus status = null;
        int option;
        
        System.out.println("\n--- Register Tenant ---");
        String personID = input.readNonBlank("Person ID: ");
        String firstName = input.readNonBlank("First Name: ");
        String lastName = input.readNonBlank("Last Name: ");
        String primaryAddress = input.readNonBlank("Primary Address: ");
        String phoneNumber = input.readNonBlank("Phone Number: ");
        String emailAddress = input.readNonBlank("Email Address: ");
        String employmentStatus = input.readNonBlank("Employment Status: ").toUpperCase();
        try {
            status = EmploymentStatus.valueOf(employmentStatus);
        }catch (IllegalArgumentException e){
            System.out.println("Invalid entry for Employment Status - Could not register successfully");
            return;
        }
        Integer creditRatingScore = input.readInt("Credit Rating Score: ", 0, 100);
        String emergencyContact = input.readNonBlank("Emergency Contact: ");
        
       
        try {
            //calls verifyFields withing the EstateCompanyClass
            currentRegisterClient = company.registerClient(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, status, creditRatingScore, emergencyContact);
            System.out.println("=====> Fields entered successfully");
            System.out.println("=====> personID verified as unique");
        } catch (IllegalArgumentException ex) {
            System.out.println("Could not register tenant: " + ex.getMessage());
        }
        //register client after fields verified
        
        System.out.println("\n--- Confirm Tenant Registration? ---");
        System.out.println("1. Yes");
        System.out.println("2. No");
        option = readInteger("Select an option: ");
        
        switch(option){
            case 1:
                break;
            case 2:
                return;
        }

        company.registerClient(currentRegisterClient, personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, status, creditRatingScore, emergencyContact);
        System.out.println("=====> Tenant registered successfully");
    }

    public static void registerPropertyInputForm(InputHelper input, RealEstateCompany company){
        
        System.out.println("\n--- Select Property Type to Register ---");
        System.out.println("1. Register House");
        System.out.println("2. Register Apartment");
        System.out.println("0. Exit");

        InputHelper inputHelper = new InputHelper();
        int option = -1;
        do{
            option = readInteger("select an option: ");
            
            switch (option){
                case 1: 
                    registerHouseInputForm(inputHelper, company);
                    break;
                case 2:
                    registerApartmentInputForm(inputHelper, company);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
            }
        }while (option <=0 );
    }

    private static void registerHouseInputForm(InputHelper input, RealEstateCompany company){
        //Scanner scanner = new Scanner(System.in);
        registerProperty currentRegisterProperty = null;
        int option;
        
        System.out.println("\n--- Register House ---");
        String zoneID = input.readNonBlank("City Zone: ");
        try{
            company.verifyZoneID(company.zoneIDs, zoneID);
        }catch(IllegalArgumentException e){
            System.out.println("Could not register House: " + e.getMessage());
            return;
        }
        System.out.print("=====> Zone ID entered successfully\n");
        
        String houseID = input.readNonBlank("House ID: ");
        String streetAddress = input.readNonBlank("Street Address: ");
        Integer constructionYear = input.readInt("Construction Year: ", 0, 2026);
        Integer squareMetersArea = input.readInt("Square Meters Area: ", 0, 100000);
        Integer totalFloors = input.readInt("Total Floors: ", 1, 5);
        Integer totalRooms = input.readInt("Total Rooms: ", 1, 10);
        Integer totalBathrooms = input.readInt("Total Bathrooms: ", 1, 5);
        Integer basePrice = input.readInt("Base Price: ", 1, 100000000);
        
       
        try {
            //calls verifyFields withing the EstateCompanyClass
            currentRegisterProperty = company.registerProperty(streetAddress, zoneID, houseID, constructionYear, squareMetersArea, totalFloors, totalRooms, totalBathrooms, basePrice);
            System.out.println("=====> Fields entered successfully");
            
            
        } catch (IllegalArgumentException ex) {
            System.out.println("Could not register House: " + ex.getMessage());
            return;
        }
        System.out.println("\n--- Pick Owner ID from list ---");
        System.out.println(company.getOwnerIDs());
        String ownerID = input.readNonBlank("Owner ID: ");
        try{
            company.verifyPersonID(currentRegisterProperty, ownerID);
        }catch(IllegalArgumentException ex){
            System.out.println("Could not register House: " + ex.getMessage());
            return;
        }
        System.out.println("=====> personID verified as unique");
        //register client after fields verified
        
        System.out.println("\n--- Confirm House Registration? ---");
        System.out.println("1. Yes");
        System.out.println("2. No");
        option = readInteger("Select an option: ");
        
        switch(option){
            case 1:
                break;
            case 2:
                return;
        }

        company.registerProperty(currentRegisterProperty, ownerID, streetAddress, zoneID, houseID, constructionYear, squareMetersArea, totalFloors, totalRooms,totalBathrooms, basePrice);
        System.out.println("=====> House registered successfully");
    }

    private static void registerApartmentInputForm(InputHelper input, RealEstateCompany company){
        //Scanner scanner = new Scanner(System.in);
        registerProperty currentRegisterProperty = null;
        int option;
        
        System.out.println("\n--- Register Apartment ---");
        String zoneID = input.readNonBlank("City Zone: ");
        try{
            company.verifyZoneID(company.zoneIDs, zoneID);
        }catch(IllegalArgumentException e){
            System.out.println("Could not register Apartment: " + e.getMessage());
            return;
        }
        System.out.print("=====> Zone ID entered successfully\n");
        
        String buildingName = input.readNonBlank("Building Name: ");
        String streetAddress = input.readNonBlank("Street Address: ");
        String unitNumber = input.readNonBlank("Unit Number: ");
        Integer floorNumber  = input.readInt("Floor Number: ", 0, 2026);
        Integer squareMetersArea = input.readInt("Square Meters Area: ", 0, 100000);
        Integer totalRooms = input.readInt("Total Rooms: ", 1, 10);
        Integer totalBathrooms = input.readInt("Total Bathrooms: ", 1, 5);
        Integer baseRentPrice = input.readInt("Base Rent Price: ", 1, 100000000);
        
       
        try {
            //calls verifyFields within the EstateCompanyClass
            currentRegisterProperty = company.registerProperty(buildingName, streetAddress, zoneID, unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice);
            System.out.println("=====> Fields entered successfully"); 
        } catch (IllegalArgumentException ex) {
            System.out.println("Could not register Apartment: " + ex.getMessage());
            return;
        }
        System.out.println("\n--- Pick Owner ID from list ---");
        System.out.println(company.getOwnerIDs());
        String ownerID = input.readNonBlank("Owner ID: ");
        try{
            company.verifyPersonID(currentRegisterProperty, ownerID);
        }catch(IllegalArgumentException ex){
            System.out.println("Could not register apartment: " + ex.getMessage());
            return;
        }
        System.out.println("=====> personID verified as unique");
        //register client after fields verified
        
        System.out.println("\n--- Confirm Apartment Registration? ---");
        System.out.println("1. Yes");
        System.out.println("2. No");
        option = readInteger("Select an option: ");
        
        switch(option){
            case 1:
                break;
            case 2:
                return;
        }

        company.registerProperty(ownerID, currentRegisterProperty, company.buildings, ownerID, buildingName, streetAddress, zoneID, unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice);
        System.out.println("=====> Apartment registered successfully");
    }
    public static void propertyRentalInputForm(InputHelper input, RealEstateCompany company){
        System.out.println("\n--- Select Property Type to Rent ---");
        System.out.println("1. Rent House");
        System.out.println("2. Rent Apartment");
        System.out.println("0. Exit");

        InputHelper inputHelper = new InputHelper();
        int option = -1;
        do{
            option = readInteger("select an option: ");
            
            switch (option){
                case 1: 
                    houseRentalInputForm(inputHelper, company);
                    break;
                case 2:
                    apartmentRentalInputForm(inputHelper, company);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
            }
        }while (option <=0 );
    }
    public static void houseRentalInputForm(InputHelper input, RealEstateCompany company){
        //Scanner scanner = new Scanner(System.in);
        String curHouseID = null;
        PropertyRental curPropertyRental = null;
        PaymentFrequency paymentFrequency = null;
        int option;
        
        System.out.println("\n--- House Rental ---");
        System.out.println(company.getTenantIDs());
        String tenantID = input.readNonBlank("Select a Tenant ID: ");
        try{
            company.verifyTenantID(tenantID, company.tenants);
        }catch(IllegalArgumentException e){
            System.out.println("Could not rent property" + e.getMessage());
            return;
        }
        System.out.print("=====> Tenant ID entered successfully\n");
        System.out.println(company.getAvailableHousesAsString());
        curHouseID = input.readNonBlank("Select a house: ");
         try{
            company.verifyHouseID(curHouseID, company.houses);
        }catch(IllegalArgumentException e){
            System.out.println("Could not rent property" + e.getMessage());
            return;
        }
        System.out.print("=====> House ID entered successfully\n");
        
        Integer initialMonth = input.readInt("Month for today's date: ", 1, 12);
        Integer initialDay = input.readInt("Day for today's date: ", 1, 31);
        Integer initialYear = input.readInt("Year for today's date: ", 2026, 2026);
        Date initialDate = new Date(initialMonth, initialDay, initialYear);
        Integer startMonth = input.readInt("Month for start date: ", 1, 12);
        Integer startDay = input.readInt("Day for start date: ", 1, 31);
        Integer startYear = input.readInt("Year for start date: ", 2026, 3000);
        Date startDate = new Date(startMonth, startDay, startYear);
        Integer endMonth = input.readInt("Month for end date: ", 1, 12);
        Integer endDay = input.readInt("Day for end date: ", 1, 31);
        Integer endYear = input.readInt("Year for end date: ", 2026, 3000);
        Date endDate = new Date(endMonth, endDay, endYear);
        Integer agreedMonthlyRent = input.readInt("Agreed monthly rent: ", 1, 100000);
        Integer securityDepositAmount = input.readInt("Security deposit amount: ", 1, 100000);
        String tempPaymentFrequency = input.readNonBlank("Payment Frequency:").toUpperCase();
        try {
            paymentFrequency = PaymentFrequency.valueOf(tempPaymentFrequency);
        }catch (IllegalArgumentException e){
            System.out.println("Invalid entry for payment frequency - Could not rent successfully");
            return;
        }
        
        
       
        try {
            //calls verifyFields within the EstateCompanyClass
            curPropertyRental = company.verifyInputFields(curHouseID, tenantID, "Placeholder", initialDate, PropertyType.HOUSE, startDate, endDate, agreedMonthlyRent, securityDepositAmount, paymentFrequency, 0.10);
            System.out.println("=====> Fields entered successfully"); 
        } catch (IllegalArgumentException ex) {
            System.out.println("Could not rent house: " + ex.getMessage());
            return;
        }
        System.out.println("\n ---House finances---");
        System.out.println("Company fees: " + company.calculateCompanyFee(curPropertyRental));
        System.out.println("Net Payout: " + company.calculateNetPayout(curPropertyRental));

        System.out.println("\n--- Confirm House Rental? ---");
        System.out.println("1. Yes");
        System.out.println("2. No");
        option = readInteger("Select an option: ");
        
        switch(option){
            case 1:
                break;
            case 2:
                return;
        }
        company.updatePropertyStatus(curPropertyRental, company.houses.get(curHouseID));
        company.updateTenantOwnership(curPropertyRental, tenantID, company.houses.get(curHouseID), curHouseID);
        company.createRentalAgreement(curPropertyRental);
        System.out.println("=====> House rented successfully");
    }

    public static void apartmentRentalInputForm(InputHelper input, RealEstateCompany company){
        //Scanner scanner = new Scanner(System.in);
        String curApartmentUnitNo = null;
        String curBuildingName = null;
        PropertyRental curPropertyRental = null;
        PaymentFrequency paymentFrequency = null;
        int option;
        
        System.out.println("\n--- Apartment Rental ---");
        System.out.println(company.getTenantIDs());
        String tenantID = input.readNonBlank("Select a Tenant ID: ");
        try{
            company.verifyTenantID(tenantID, company.tenants);
        }catch(IllegalArgumentException e){
            System.out.println("Could not rent property" + e.getMessage());
            return;
        }
        System.out.print("=====> Tenant ID entered successfully\n");
        System.out.println(company.getAvailableApartmentsAsString());
        curBuildingName = input.readNonBlank("Select an apartment building: ");
        curApartmentUnitNo = input.readNonBlank("Select an apartment unit: ");
        
         try{
            company.verifyApartmentID(curApartmentUnitNo, curBuildingName, company.buildings);
        }catch(IllegalArgumentException e){
            System.out.println("Could not rent property" + e.getMessage());
            return;
        }
        System.out.print("=====> Apartment building and UnitNo entered successfully\n");
        
        Integer initialMonth = input.readInt("Month for today's date: ", 1, 12);
        Integer initialDay = input.readInt("Day for today's date: ", 1, 31);
        Integer initialYear = input.readInt("Year for today's date: ", 2026, 2026);
        Date initialDate = new Date(initialMonth, initialDay, initialYear);
        Integer startMonth = input.readInt("Month for start date: ", 1, 12);
        Integer startDay = input.readInt("Day for start date: ", 1, 31);
        Integer startYear = input.readInt("Year for start date: ", 2026, 3000);
        Date startDate = new Date(startMonth, startDay, startYear);
        Integer endMonth = input.readInt("Month for end date: ", 1, 12);
        Integer endDay = input.readInt("Day for end date: ", 1, 31);
        Integer endYear = input.readInt("Year for end date: ", 2026, 3000);
        Date endDate = new Date(endMonth, endDay, endYear);
        Integer agreedMonthlyRent = input.readInt("Agreed monthly rent: ", 1, 100000);
        Integer securityDepositAmount = input.readInt("Security deposit amount: ", 1, 100000);
        String tempPaymentFrequency = input.readNonBlank("Payment Frequency:").toUpperCase();
        try {
            paymentFrequency = PaymentFrequency.valueOf(tempPaymentFrequency);
        }catch (IllegalArgumentException e){
            System.out.println("Invalid entry for payment frequency - Could not rent successfully");
            return;
        }
        
        
       
        try {
            //calls verifyFields within the EstateCompanyClass
            curPropertyRental = company.verifyInputFields(curApartmentUnitNo, tenantID, "placeholder for verification", initialDate, PropertyType.APARTMENT, startDate, endDate, agreedMonthlyRent, securityDepositAmount, paymentFrequency, 0.10);
            System.out.println("=====> Fields entered successfully"); 
        } catch (IllegalArgumentException ex) {
            System.out.println("Could not rent apartment: " + ex.getMessage());
            return;
        }
        System.out.println("\n ---Apartment finances---");
        System.out.println("Company fees: " + company.calculateCompanyFee(curPropertyRental));
        System.out.println("Net Payout: " + company.calculateNetPayout(curPropertyRental));

        System.out.println("\n--- Confirm Apartment Rental? ---");
        System.out.println("1. Yes");
        System.out.println("2. No");
        option = readInteger("Select an option: ");
        
        switch(option){
            case 1:
                break;
            case 2:
                return;
        }
        company.updatePropertyStatus(curPropertyRental, company.buildings.get(curBuildingName).getApartments().get(curApartmentUnitNo));
        company.updateTenantOwnership(curPropertyRental, tenantID, company.buildings.get(curBuildingName).getApartments().get(curApartmentUnitNo), curApartmentUnitNo);
        company.createRentalAgreement(curPropertyRental);
        System.out.println("=====> Apartment rented successfully");
    }
    public static void propertySaleInputForm(InputHelper input, RealEstateCompany company){
        
        
        System.out.println("\n--- Select Property Type to Buy ---");
        System.out.println("1. Buy House");
        System.out.println("2. Buy Apartment");
        System.out.println("0. Exit");

        InputHelper inputHelper = new InputHelper();
        int option = -1;
        do{
            option = readInteger("select an option: ");
            
            switch (option){
                case 1: 
                    houseSaleInputForm(inputHelper, company);
                    break;
                case 2:
                    apartmentSaleInputForm(inputHelper, company);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
            }
        }while (option <=0 );
    }

    public static void houseSaleInputForm(InputHelper input, RealEstateCompany company){
        PropertySale curPropertySale = null;
        double curCommission = 0;
        
        System.out.println("\n--- House Sale ---");
        System.out.println(company.getAvailableHousesAsString());
        String houseID = input.readNonBlank("Select a House ID: ");
        try{
            company.propertySale(houseID);
        }catch(IllegalArgumentException e){
            System.out.println("Could not complete house sale: " + e.getMessage());
            return;
        }
        System.out.println(company.getHouses().get(houseID).getOwnerID());
        String ownerID = input.readNonBlank("Owner ID: ");
        System.out.println(company.getOwnerIDs());
        String buyerPersonID = input.readNonBlank("Buyer person ID: ");
        try{
            company.propertySale(houseID, ownerID, buyerPersonID);
        }catch(IllegalArgumentException e){
            System.out.println("Could not complete house sale: " + e.getMessage());
            return;
        }
        Integer saleDateMonth = input.readInt("Sale date month: ", 1, 12);
        Integer saleDateDay = input.readInt("Sale date day: ", 1, 31);
        Integer saleDateYear = input.readInt("Sale date year: ", 2026, 3000);
        Integer agreedSalePrice = input.readInt("Agreed sale price: ", 0, 100000);
        double companyCommissionPercentage = input.readDouble("Company commission percentage as decimal: ", 0, 1);
        Integer deedTransferNumber = input.readInt("Deed transfer number: ", 0, 100000);

        try{
            curPropertySale = company.propertySale(houseID, ownerID, buyerPersonID, new Date(saleDateMonth, saleDateDay, saleDateYear), agreedSalePrice, companyCommissionPercentage, deedTransferNumber);
            curCommission = company.propertySale(curPropertySale);
        }catch(IllegalArgumentException e){
            System.out.print("Could not complete house sale: " + e.getMessage());
            return;
        }
        System.out.println("Sales commission: " + curCommission);
        System.out.println("Seller net proceeds: " + (agreedSalePrice - curCommission));

        System.out.println("\n--- Confirm Finances? ---");
        System.out.println("1. Yes");
        System.out.println("2. No");
        Integer option = readInteger("Select an option: ");
        
        switch(option){
            case 1:
                break;
            case 2:
                return;
        }
        System.out.println("\n =====> Finances confirmed");
        System.out.println("\n--- Confirm Property Sale and Ownership Transfer?");
        System.out.println("1. Yes");
        System.out.println("2. No");
        option = readInteger("Select an option: ");
        
        switch(option){
            case 1:
                break;
            case 2:
                return;
        }
        try{
            company.propertySale(curPropertySale, false);
        }catch(IllegalArgumentException e){
            System.out.println("Could not complete house sale: " + e.getMessage());
            return;
        }
        System.out.println("=====> House sold and ownership transferred successfully");
    }

    public static void apartmentSaleInputForm(InputHelper input, RealEstateCompany company){
        PropertySale curPropertySale = null;
        double curCommission = 0;
        
        System.out.println("\n--- Apartment Sale ---");
        System.out.println(company.getAvailableApartmentsAsString());
        String buildingName = input.readNonBlank("Select a building: ");
        String unitNo = input.readNonBlank("Select a unit number: ");
        try{
            company.propertySale(buildingName, unitNo);
        }catch(IllegalArgumentException e){
            System.out.println("Could not complete apartment sale: " + e.getMessage());
            return;
        }
        System.out.println(company.getBuildings().get(buildingName).getApartments().get(unitNo).getOwnerID());
        String ownerID = input.readNonBlank("Owner ID: ");
        System.out.println(company.getOwnerIDs());
        String buyerPersonID = input.readNonBlank("Buyer person ID");
        try{
            company.propertySale(buildingName, unitNo, ownerID, buyerPersonID);
        }catch(IllegalArgumentException e){
            System.out.println("Could not complete apartment sale: " + e.getMessage());
            return;
        }
        Integer saleDateMonth = input.readInt("Sale date month: ", 1, 12);
        Integer saleDateDay = input.readInt("Sale date day: ", 1, 31);
        Integer saleDateYear = input.readInt("Sale date year: ", 2026, 3000);
        Integer agreedSalePrice = input.readInt("Agreed sale price: ", 0, 100000);
        double companyCommissionPercentage = input.readDouble("Company commission percentage as decimal: ", 0, 1);
        Integer deedTransferNumber = input.readInt("Deed transfer number: ", 0, 100000);

        try{
            curPropertySale = company.propertySale(buildingName, unitNo, ownerID, buyerPersonID, new Date(saleDateMonth, saleDateDay, saleDateYear), agreedSalePrice, companyCommissionPercentage, deedTransferNumber);
            curCommission = company.propertySale(curPropertySale);
        }catch(IllegalArgumentException e){
            System.out.print("Could not complete apartment sale: " + e.getMessage());
            return;
        }
        System.out.println("Sales commission: " + curCommission);
        System.out.println("Seller net proceeds: " + (agreedSalePrice - curCommission));

        System.out.println("\n--- Confirm Finances? ---");
        System.out.println("1. Yes");
        System.out.println("2. No");
        Integer option = readInteger("Select an option: ");
        
        switch(option){
            case 1:
                break;
            case 2:
                return;
        }
        System.out.println("\n =====> Finances confirmed");
        System.out.println("\n--- Confirm Property Sale and Ownership Transfer?");
        System.out.println("1. Yes");
        System.out.println("2. No");
        option = readInteger("Select an option: ");
        
        switch(option){
            case 1:
                break;
            case 2:
                return;
        }
        try{
            company.propertySale(curPropertySale, true);
        }catch(IllegalArgumentException e){
            System.out.println("Could not complete apartment sale: " + e.getMessage());
            return;
        }
        System.out.println("=====> Apartment sold and ownership transferred successfully");
    }

    private static void estimateRentInputForm(InputHelper input, RealEstateCompany company){
        System.out.println("***Estimate Rent***");
        System.out.println("1. House");
        System.out.println("2. Apartment");

        int choice = input.readInt("Select property type: ", 1, 2);

        Property property = null;

        if(choice == 1){
            String houseID = input.readNonBlank("House ID: ");

            property = company.houses.get(houseID);
        }else if(choice == 2){
            //System.out.println("Enter Building Name: ");
            //String buildingName = input.nextLine().trim();
            String buildingName = input.readNonBlank("Building Name: ");
            //System.out.println("Enter Unit Number: ");
            //String unitNumber = input.nextLine().trim();
            String unitNumber = input.readNonBlank("Unit Number: ");

            if(company.buildings.containsKey(buildingName)){
                property = company.buildings.get(buildingName).getApartments().get(unitNumber);
            }
        }if(property == null){
            System.out.println("Property not found.");
            return;
        }
        try{
            double estimatedRent = ManagementFeatures.estimateRentAndManagementCosts(property);

            System.out.println("Estimated monthly rent: $" + estimatedRent);
        }catch(IllegalArgumentException e){
            System.out.println("Invalid input");
        }
    }

    private static void modifyDeleteClientInputForm(InputHelper input, RealEstateCompany company){
        System.out.println("***Modify/Delete Client***");
        
        // you need to ask if they are an owner or tenant first you can't just try to grab the key from both you'll get an error
        String clientID = input.readNonBlank("Client ID: "); 
        PropertyOwner owner = company.owners.get(clientID);
        Tenant tenant = company.tenants.get(clientID);

        if(owner == null && tenant == null){
            System.out.println("Client not found");
            return;
        }

        System.out.println("1. Modify Client");
        System.out.println("2. Delte Client");

        int choice = input.readInt("Select an option: ", 1, 2);

        if(choice == 1){
            modifyClientForm(input, company, clientID, owner, tenant);
            
        //switch(2)DELETE CLIENT
        }else{
            boolean confirmed = input.readLine("Are you sure that you want to delete this client? (Y/N) ").trim().equalsIgnoreCase("Y");

                String result = ManagementFeatures.deleteClient(company, clientID, confirmed);
                System.out.println(result);

        }
    }

    private static void modifyClientForm(InputHelper input, RealEstateCompany company, String clientID, PropertyOwner owner, Tenant tenant){
         System.out.println("Leave a field empty to keep its current value");

            String firstName = input.readLine("New First Name: ").trim();

            String lastName = input.readLine("New Last Name: ").trim();

            String address = input.readLine("New Address: ").trim();

            String phone = input.readLine("New phone number: ").trim();

            String email = input.readLine("New email: ").trim();

            String bankAccount = null;
            String taxID = null;
            String payoutMethod = null;
            String commissionRate = null;

            String employment = null;
            Integer creditRating = null;
            String emergencyContact = null;

             //if == owner than do the owner fileds else do the tenant fields
            if(owner != null){
                bankAccount = input.readLine("New bank account number: ").trim();

                taxID = input.readLine("New tax ID: ").trim();

                payoutMethod = input.readLine("New preferred paying method: ").trim();

                commissionRate = input.readLine("New commission agreement rate: ").trim();
            }
            if (tenant != null){
                employment = input.readLine("New employment status: ").trim();

                creditRating = input.readInt("New credit rating score: ", 0, 100);

                emergencyContact = input.readLine("New emergency contact: ").trim();
            }//end tenant
            System.out.println("Confirm Changes?");
            boolean confirmed = input.readLine("(Y/N): ").trim().equalsIgnoreCase("Y");

            if(!confirmed){
                System.out.println("Modification cancelled");
                return;
            }
            String result = ManagementFeatures.modifyClient(company, clientID, firstName, lastName, address, phone, email, bankAccount, taxID, payoutMethod, commissionRate, employment, creditRating, emergencyContact);

            System.out.println(result);
    }

    private static void modifyDeletePropertyInputForm(InputHelper input, RealEstateCompany company){

            System.out.println("***Modify/Delete Property***");

            System.out.println("For a house, enter its House ID;");
            System.out.println("For an apartment, enter BuildingName#UnitNumber");

            String propertyID = input.readNonBlank("Enter Property ID: ");

            System.out.println("1. Modify Property");
            System.out.println("2. Delte Property");

            int choice = input.readInt("Select an option: ", 1, 2);

            if(choice == 1){
                
                modifyPropertyForm(input, company, propertyID);

            }else{
                //System.out.println("Are you sure you want to delete this property? (Y/N)");

                boolean confirmed = input.readLine("Are you sure you want to delete this property? (Y/N)").trim().equalsIgnoreCase("Y");
                String result = ManagementFeatures.deleteProperty(company, propertyID, confirmed);

                System.out.println(result);
            }
    }

    private static void modifyPropertyForm(InputHelper input, RealEstateCompany company, String propertyID){
                System.out.println("Enter new property information");
                System.out.println("Leave a field empty to keep its current value");

                String streetAddress = input.readLine("Street Address: ").trim();

                String zoneID = input.readLine("Zone ID: ").trim();

                Integer constructionYear = null;
                Integer squareMetersArea = null;
                Integer totalFloors = null;
                Integer totalRooms = null;
                Integer totalBathrooms = null;
                Integer baseRentPrice = null;
                Integer floorNumber = null;

                Property property = findPropertyForMenu(propertyID);

                if(property == null){
                    System.out.println("Property not found");
                    return;
                }
                if(property instanceof House){
                    constructionYear = readOptionalInt(input, "New Construction Year: ", 1, 2026);
                    totalFloors = readOptionalInt(input, "New Total Floors: ", 1, 100);
                }else if(property instanceof Apartment){
                    floorNumber = readOptionalInt(input, "New Floor Number: ", 0, 100);
                }
                squareMetersArea = readOptionalInt(input, "New Square Meters Area: ", 1, 100000);
                totalRooms = readOptionalInt(input, "New Total Rooms: ", 1, 100);
                totalBathrooms = readOptionalInt(input, "New Total Bathrooms: ", 1, 100);
                baseRentPrice = readOptionalInt(input, "New Base Rent Price: ", 0, 100000000);

                System.out.println("Confirm changes?");
                boolean confirmed = input.readLine("(Y/N): ").trim().equalsIgnoreCase("Y");

                if(!confirmed){
                    System.out.println("Modification cancelled");
                    return;
                }

                String result = ManagementFeatures.modifyProperty(company, propertyID, streetAddress, zoneID, constructionYear, squareMetersArea, totalFloors, totalRooms, totalBathrooms, baseRentPrice, floorNumber);
                System.out.println(result);
    }

    private static Property findPropertyForMenu(String propertyID){
        if(company.houses.containsKey(propertyID)){
            return company.houses.get(propertyID);
        }
        //because it was previously defined that property ID is building name + # + unit number = if propertyID will be split at # we can get both
        if(propertyID.contains("#")){
            String[] parts = propertyID.split("#", 2);

            if(parts.length == 2){
                String buildingName = parts[0];
                String unitNumber = parts[1];

                Building building = company.buildings.get(buildingName);

                if(building != null){
                    return building.getApartments().get(unitNumber);
                }
            }
        }
        return null;
    }

    private static Integer readOptionalInt(InputHelper input, String prompt, int min, int max){
        while(true){
            String value = input.readLine(prompt).trim();

            if(value.isEmpty()){
                return null;
            }
            try{
                int number = Integer.parseInt(value);

                if(number >= min && number <= max){
                    return number;
                }
                System.out.println("Enter a number between "+ min + " and " + max);
            }catch(NumberFormatException e){
                System.out.println("Please enter a whole number");
            }
        }
    }

    private static Date readDate(InputHelper input, String description){
            System.out.println("\n" + description);

            int month = input.readInt("Month: ", 1, 12);
            int day = input.readInt("Day: ", 1, 31);
            int year = input.readInt("Year: ", 1, 9999);

            return new Date(month, day, year);
    }

    private static PaymentFrequency readPaymentFrequency(InputHelper input){
            String value = input.readNonBlank("Payment Frequency (MONTHLY, etc.): ");
            try{
                return PaymentFrequency.valueOf(value.trim().toUpperCase());
            }catch(IllegalArgumentException e){
                System.out.println("Invalid payment frequency");
                return null;
            }
    }


    public static void initializeZoneIDs(RealEstateCompany company){
        System.out.println("got to initialize");
        Map<String, CityZone> zones = new HashMap<>();
        zones.put("1", new CityZone("1", 1000));
        zones.put("2", new CityZone("2", 1000));
        zones.put("3", new CityZone("3", 1000));

        company.setZoneIDs(zones);
    }
    public static void initializeOwners(RealEstateCompany company){
        Map<String, PropertyOwner> owners = new HashMap<>();
        owners.put("123", new PropertyOwner("123", "Diego", "Pozos", "Address", "9719901528", "diegorpozos@gmail.com","555", "111", "bank", 0.3));
        owners.put("456", new PropertyOwner("456", "Evie", "Grimm", "Address2", "1230912821", "eclairgrimm@gmail.com","222", "333", "bank", 0.4));
        company.setOwners(owners);
    }
    public static void initializeTenants(RealEstateCompany company){
        Map<String, Tenant> tenants = new HashMap<>();
        tenants.put("123", new Tenant("123", "Diego", "Pozos", "Address", "9719901528", "diegorpozos@gmail.com", EmploymentStatus.EMPLOYED, 800, "Person"));
        tenants.put("456", new Tenant("456", "Di", "P", "Aess", "97199", "diegorpoz", EmploymentStatus.EMPLOYED, 50, "Person2"));
        
        company.setTenants(tenants);
    }
    public static void initializeProperties(RealEstateCompany company){
        company.setProperties(null);
    }
    public static void initializeRentalAgreements(RealEstateCompany company){
        Map<String, RentalAgreement> rentalAgreements = new HashMap<>();
        rentalAgreements.put("000", new RentalAgreement("000", new Date(1, 1, 2026), PropertyType.HOUSE, new Date(2,2,2027), new Date(3,3,2028), 1000, 250, PaymentFrequency.MONTHLY));
        company.setRentalAgreements(rentalAgreements);
    }
    public static void initializeHouses(RealEstateCompany company){
        Map<String, House> houses = new HashMap<>();
        House curHouse = new House("address", PropertyStatus.AVAILABLE, new CityZone("1", 100), "111", "123", 2008, 1000, 1, 1, 1, 1000);
        houses.put("111", curHouse);
        company.getOwners().get(curHouse.getOwnerID()).setHouses(houses);
        company.setHouses(houses);   
    }
    public static void initializeBuildingsAndApartments(RealEstateCompany company){
        Map<String, Building> buildings = new HashMap<>();
        Map<String, Apartment> apartments = new HashMap<>();
        Apartment curApartment = new Apartment("123", "The verve", "address", PropertyStatus.AVAILABLE, new CityZone("1", 500), "888", 3, 500, 2, 1, 1500);
        apartments.put("888", curApartment);
        Building curBuilding = new Building(apartments, "address", PropertyStatus.AVAILABLE, "222", new CityZone("1", 500), "The verve");
        buildings.put("The verve", curBuilding);
        company.getOwners().get(curApartment.getOwnerID()).setBuildings(buildings);
        company.setBuildings(buildings);
    }

    public static void FR9(InputHelper input, RealEstateCompany company){
        System.out.println("\n===== MODIFY/DELETE PROPERTY =====");

        String propertyID = input.readNonBlank("Enter house ID or BuildingName#UnitNumber:");

        Property property = PropertyManagement.findProperty(company, propertyID);

        if (property == null) {
            System.out.println("Property not found.");
            return;
        }
        System.out.println(PropertyManagement.displayProperty(company, propertyID));

        System.out.println("1. Modify property");
        System.out.println("2. Delete property");
        System.out.println("0. Cancel");

        int choice = input.readInt();

        if (choice == 1) {
            System.out.println("Enter new street address (blank to keep current):");
            String address = input.readLine();

            System.out.println("Enter new zone ID (blank to keep current):");
            String zone = input.readLine();

            String result = PropertyManagement.modifyProperty(company, propertyID, blankToNull(address), blankToNull(zone), null, null, null, null, null, null, null);

            System.out.println(result);
        } else if (choice == 2) {
            System.out.println("Confirm property deletion? (yes/no)");
            String answer = input.readLine();

            boolean confirmed = answer.equalsIgnoreCase("yes");

            System.out.println(PropertyManagement.deleteProperty(company, propertyID, confirmed));
        }
    }

    public static void FR8(InputHelper input, RealEstateCompany company) {
        System.out.println("***Modify/Delete Client***");
        String personID = input.readNonBlank("Enter Client ID");

        Client client = ClientManagement.findClient(company, personID);

        if(client == null){
            System.out.println("Client not found");
            return;
        }
        String details = ClientManagement.displayClient(company, personID);

        System.out.println(details);

        if (ClientManagement.findClient(company, personID) == null) {
            return;
        }
        System.out.println("1. Modify client");
        System.out.println("2. Delete client");
        System.out.println("0. Cancel");

        int choice = input.readInt("Select option", 0, 2);

        if(choice == 0){
            return;
        }

        if (choice == 1) {
            String firstName = input.readLine("Enter new first name (blank to keep current):");

            String lastName = input.readLine("Enter new last name (blank to keep current):");

            String address = input.readLine("Enter new address (blank to keep current):");

            String phone = input.readLine("Enter new phone (blank to keep current):");

            String email = input.readLine("Enter new email (blank to keep current):");

            String bankAccount = null;
            String taxID = null;
            String payoutMethod = null;
            Double commissionRate = null;

            String employment = null;
            Integer creditRating = null;
            String emergencyContact = null;
            
            if (client instanceof PropertyOwner) {
                bankAccount = input.readLine("New bank account number: ");
                taxID = input.readLine("New tax ID: ");
                payoutMethod = input.readLine("New preferred payout method: ");

                String rate = input.readLine("New commission rate (blank to keep current): ");

                if (!rate.trim().isEmpty()) {
                    try {
                        commissionRate = Double.parseDouble(rate.trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid commission rate.");
                        return;
                    }
                }
            }

            if (client instanceof Tenant) {
                employment = input.readLine("New employment status: ");

                String credit = input.readLine("New credit rating score (blank to keep current): ");

                if (!credit.trim().isEmpty()) {
                    try {
                       creditRating = Integer.parseInt(credit.trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid credit rating.");
                        return;
                    }
                }

                emergencyContact = input.readLine("New emergency contact: ");
            }

            String confirmation =
                    input.readLine("Confirm changes? (Y/N): ");

            if (!confirmation.equalsIgnoreCase("Y")) {
                System.out.println("Modification cancelled.");
                return;
            }

            String result = ClientManagement.modifyClient(company, personID, blankToNull(firstName), blankToNull(lastName), blankToNull(address), blankToNull(phone), blankToNull(email), null, null, null, null, null, null, null);
            
            System.out.println(result);
        }else if (choice == 2) {
            String answer = input.readNonEmpty("Confirm deletion? (Y/N)");

            boolean confirmed = answer.equalsIgnoreCase("Y");

            System.out.println(ClientManagement.deleteClient(company, personID, confirmed));
        }
    }
    private static String blankToNull(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        return value.trim();
    }
    private static int readInteger(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void clearScreen() {
    try {
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")) {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } else {
            new ProcessBuilder("clear").inheritIO().start().waitFor();
        }
    } catch (Exception e) {
        // Fallback if commands are restricted
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}

}   