package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PropertyReport{

    public static void runReport(List<Property> properties){
        Scanner scanner = new Scanner(System.in);


        System.out.println("Please input the property type (House/Apartment): ");
        String type = scanner.nextLine();

        System.out.println("Please input the availability status (Available, Rented, Sold, Under Maintenance): ");
        String status = scanner.nextLine();

        System.out.println("CityZone");
        String zone = scanner.nextLine();

        System.out.println("minPrice");
        double minPrice = scanner.nextDouble();

        System.out.println("maxPrice");
        double maxPrice = scanner.nextDouble();

        System.out.println("min Rooms");
        int rooms = scanner.nextInteger();

        System.out.println("min Bathrooms");
        int bathrooms = scanner.nextInteger();

        System.out.println("min Area (m2): ");
        double area = scanner.nextDouble();

        //think if isEMpty any of the variables
        String appliedFilters = "Property type: " + type + "\n" 
        + "Availability status: " + status + "\n"
        + "CityZone" + zone + "\n" 
        + "minPrice" + minPrice + "\n" 
        + "maxPrice" + maxPrice + "\n"
        + "min Rooms" + rooms + "\n" 
        + "min Bathrooms" + bathrooms + "\n" 
        + "min Area (m2): " + area + "\n";

        System.out.println("Selected Filters: " + appliedFilters);
        System.out.println("Confirm Search? (Y/N)");
        String search = scanner.nextLine();
        search.toUpperCase()
        //maybe change to .equalsIgnoreCase("N")
        if(!scearch.equals("Y")){
            System.out.println("Search cancelled");
            return;
        }

        System.out.println("Report Result)
    }


}