package cli;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import model.RealEstateCompany;
import model.PropertyOwner;
import model.Tenant;
import model.EmploymentStatus;
import model.registerClient;

public class MainMenu {

    public static RealEstateCompany company;
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        InputHelper inputHelper = new InputHelper();
        company = new RealEstateCompany("RealEstateCompany");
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
                    System.out.println("call method here");
                    break;

                case 3:
                    System.out.println("call method here");
                    break;

                case 4:
                    System.out.println("call method here");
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
                    System.out.println("call method here");
                    break;
                case 9:
                    System.out.println("call method here");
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
        System.out.println("\n=== FUEL STATION ===");
        System.out.println("1. Register Client");
        System.out.println("2. Register Property");
        System.out.println("3. Property Rental");
        System.out.println("4. Property Sale");
        System.out.println("0. Exit");
    }

    private static void registerClientInputForm(InputHelper input, RealEstateCompany company) {
        System.out.println("\n--- Select Stakeholder Role ---");
        System.out.println("1. Register owner");
        System.out.println("2. Refuel tenant");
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
                    break;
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
        String commissionAgreementRate = input.readNonBlank("Commission Agreement Rate: ");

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
        String employmentStatus = input.readNonBlank("Employment Status: ");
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