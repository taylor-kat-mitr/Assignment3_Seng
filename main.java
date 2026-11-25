package Model;

public class Main{
    private static Scanner input = new Scanner(System.in);

    private static RealEstateCompany company = new RealEstateCompany();

    private static ArrayList<Account> accounts = new ArrayList<>();

    private static ArrayList<Account> apartments = new ArrayList<>();
    private static ArrayList<Account> tenancies = new ArrayList<>();

    private static Client loggedInClient = null;

    public static void main(String[] args) {

        boolean launch = true;
        
        while(launch) {
            //display the menu

            System.out.println("----MAIN MENU----");
            System.out.println("WELCOME TO THE REAL ESTATE COMPANY");
            System.out.println("");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. View Available Apartments");
            System.out.println("4. Exit");
            System.out.println("Chose an option from the menu above and enter the number");

            int choice = Input.getInt("Enter your choice: ");
            switch(choice){
                case 1:
                    registerClient();
                    break;
                case 2:
                    loginClient();
                    break;
                case 3:
                    searchApartments();
                    break;
                case 4:
                    launch = false;
                    System.out.println("Thank you for using the Real Estate Company website!");
                    break;

                default:
                    System.out.println("Invalid input. Please try again");
                    break;
            }
        }
        input.close();
}

private static void register(){
    System.out.println("Registration");

    //1 is a Tenant, 2 is a Property Owner
    int choice = Input.getInt(" ");

    if(choice != 1 && choice !=2){
        System.out.println("Invalid input");
        return;
    }

    //getting user details
    System.out.println("Enter your id: ");
    String id = input.nextLine();

    System.out.println("Enter your first name: ");
    String firstName = input.nextLine();

    System.out.println("Enter your last name: ");
    String lastName = input.nextLine();

    System.out.println("Enter your address: ");
    String address = input.nextLine();

    System.out.println("Enter your phone number: ");
    String phoneNumber = input.nextLine();

    System.out.println("Enter your email: ");
    String email = input.nextLine();

    //need to check if the email is already registered

    if(choice == 1){
        //for the tenant
//CHECK IF EMPLOYMENT STATUS IS BEIMG RECEIVED CORRECTLY (a.k.a. string and then checking if the info is correct, or imidiatly save as STATUS)
        System.out.println("Employment status: ");
        String employment = input.nextLine();

        System.out.println("Credit rating score: ");
        double creditScore = readDouble();

        System.out.println("Emergency Contact: ");
        String emergencyContact = input.nextLine();

        new 
    }

    if(choice == 2){
        //for the property owner
    }

}

private static void login(){}

}