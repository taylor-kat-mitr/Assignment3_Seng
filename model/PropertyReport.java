package model;

//prevent login in empty variables.

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PropertyReport{

    public static void runReport(List<Property> properties){
        Scanner scanner = new Scanner(System.in);

        System.out.println("***Property Consultation and Reports***");
        System.out.println("");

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
        int rooms = scanner.nextInt();

        System.out.println("min Bathrooms");
        int bathrooms = scanner.nextInt();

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
        search.toUpperCase();
        //maybe change to .equalsIgnoreCase("N")
        if(!search.equalsIgnoreCase("Y")){
            System.out.println("Search cancelled");
            return;
        }
        //display the resukts again
        System.out.println("---Report Results---");
        System.out.println("Applied Filters: " + appliedFilters);
        System.out.println("-----------------------------------");

        for(Property p : properties){
            String pType, id, pZone;
            int pRooms, pBathrooms, pArea, pPrice;

            if(p instanceof House){
                House h = (House)p;
                pType = "House";
                id = h.getHouseID();
                pZone = h.getZoneID().getZoneID();
                pRooms = h.getTotalRooms();
                pBathrooms = h.getTotalBathrooms();
                pArea = h.getSquareMetersArea();
                pPrice = h.getBaseRentPrice();
            }else if(p instanceof Apartment){
                Apartment a = (Apartment) p;
                pType = "Apartment";
                id = a.getBuildingName() + " #" + a.getUnitNumber();
                pZone = a.getZoneID().getZoneID();
                pRooms = a.getTotalRooms();
                pBathrooms = a.getTotalBathrooms();
                pArea = a.getSquareMetersArea();
                pPrice = a.getBaseRentPrice();
            }else{continue;}

            if(!pType.equalsIgnoreCase(type)) continue;

            if(!zone.equalsIgnoreCase("All") && !pZone.equalsIgnoreCase(zone)) continue;
            if(pPrice < minPrice || pPrice > maxPrice) continue;
            if(pRooms < rooms)continue;
            if(pBathrooms < bathrooms) continue;
            if(pArea < area) continue;

            foundAny = false;
            System.out.println(pType + " | " + id + " | " 
            + p.getPropertyStatus() + " | " 
            + pZone + " | " + pRooms + " | " 
            + pBathrooms + " | " + pArea + " | " pPrice);
        }
        if(!foundAny){
            System.out.println("No properties match your selected filters");
        }
    }


}