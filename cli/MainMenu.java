package cli;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import model.RealEstateCompany;
import model.PropertyOwner;
import model.Tenant;

public class MainMenu {

    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        InputHelper inputHelper = new InputHelper();
        RealEstateCompany company = new RealEstateCompany("RealEstateCompany");
        initializeOwners(company);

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
        System.out.println("1. Register vehicle");
        System.out.println("2. Refuel vehicle");
        System.out.println("3. Diagnose vehicle");
        System.out.println("4. Display vehicles");
        System.out.println("0. Exit");
    }

    private static void registerClientInputForm(InputHelper input, RealEstateCompany company) {
        System.out.println("\n--- Select Stakeholder Role ---");
        System.out.println("1. Register owner");
        System.out.println("2. Refuel tenant");
        System.out.println("0. Exit");

        InputHelper inputHelper = new InputHelper();
        int option;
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
        }while (option !=0 );
        input.close();
    }

    private static void registerOwnerInputForm(InputHelper input, RealEstateCompany EstateCompany){
        System.out.println("\n--- Register Owner ---");
        String personID = input.readNonBlank("Person ID: ");
        String firstName = input.readNonBlank("First Name: ");
        String lastName = input.readNonBlank("Last Name: ");
        String primaryAddress = input.readNonBlank("Primary Address: ");
        String phoneNumber = input.readNonBlank("Phone Number: ");
        String emailAddress = input.readNonBlank("Email Address: ");
        String  bankAccountNo = input.readNonBlank("Bank Account No.: ");
        String taxID = input.readNonBlank("Tax ID: ");
        String preferredPayoutMethod = input.readNonBlank("Preferred Payout Method: ");
        String commissionAgreementRate = input.readNonBlank("Commission Agreement Rate: ");

        try {
            EstateCompany.registerClient(personID, firstName, lastName, primaryAddress, phoneNumber, 
                emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
            System.out.println("=====> Owner registered successfully.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Could not register owner: " + ex.getMessage());
        }
    }
    private static void registerTenantInputForm(InputHelper input, RealEstateCompany EstateCompany){
        System.out.println("\n--- Register Owner ---");
        String personID = input.readNonBlank("Person ID: ");
        String firstName = input.readNonBlank("First Name: ");
        String lastName = input.readNonBlank("Last Name: ");
        String primaryAddress = input.readNonBlank("Primary Address: ");
        String phoneNumber = input.readNonBlank("Phone Number: ");
        String emailAddress = input.readNonBlank("Email Address: ");
        String employmentStatus = input.readNonBlank("Employment Status: ");
        String creditRatingScore = input.readNonBlank("Credit Rating Score: ");
        String emergencyContract = input.readNonBlank("Emergency Contact: ");

        try {
            station.registerClient(personID, firstName, lastName, primaryAddress, phoneNumber, 
                emailAddress, employmentStatus, creditRatingScore, emergencyContract);
            System.out.println("=====> Tenant registered successfully.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Could not register Tenant: " + ex.getMessage());
        }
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