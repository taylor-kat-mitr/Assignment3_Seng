package cli;

import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import model.RealEstateCompany;
import model.PropertyOwner.java;
import model.Tenant.java;

public class MainMenu {

    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        InputHelper inputHelper = new InputHelper();
        RealEstateCompany company = new RealEstateCompany("Example Fuel Station");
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


    private static void registerVehicleInputForm(FuelStation station) {
        System.out.print("\nEnter vehicle plate: ");
        String plate = input.nextLine().trim().toUpperCase();

        System.out.print("Enter vehicle model: ");
        String model = input.nextLine().trim();

        System.out.print("Enter fuel tank capacity (litres): ");
        double tankCapacity = readDouble();

        System.out.print("Enter current fuel level (litres): ");
        double currentFuel = readDouble();

        Vehicle vehicle = new Vehicle(plate, model, tankCapacity, currentFuel);
        station.registerVehicle(vehicle);
        System.out.println("Vehicle registered successfully.");
    }

 
    private static void registerVehicleInputForm(InputHelper input, FuelStation station) {
        System.out.println("\n--- Select Stakeholder Role ---");
        System.out.println("1. Register vehicle");
        System.out.println("2. Refuel vehicle");
        System.out.println("0. Exit");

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
            station.registerClient(personID, firstName, lastName, primaryAddress, phoneNumber, 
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
        String employmentStatus = input.readNonBlank("Bank Account No.: ");
        String creditRatingScore = input.readNonBlank("Tax ID: ");
        String emergencyContract = input.readNonBlank("Preferred Payout Method: ");

        try {
            station.registerClient(personID, firstName, lastName, primaryAddress, phoneNumber, 
                emailAddress, employmentStatus, creditRatingScore, emergencyContract);
            System.out.println("=====> Tenant registered successfully.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Could not register owner: " + ex.getMessage());
        }
    }

}   