package model;

//prevent login in empty variables.

import cli.InputHelper; //got recomended as I was reading the Scanner library

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PropertyReport{

    public static void runReport(List<Property> properties, InputHelper input){

        System.out.println("***Property Consultation and Reports***");
        System.out.println("");

        if (properties == null || properties.isEmpty()) {
            System.out.println("No properties are currently registered.");
            return;
        }

        //System.out.println("Please input the property type (House/Apartment): ");
        String type = input.readNonBlank("Property type (House/Apartment/All): ").trim().toUpperCase();

        if(!type.equals("HOUSE") && !type.equals("APARTMENT") && !type.equals("ALL")){
            System.out.println("Invalid property type");
            return;
        }

        //System.out.println("Please input the availability status (Available, Rented, Sold, Under Maintenance): ");
        String status = input.readNonBlank("Please input the availability status (Available, Rented, Sold, Under Maintenance, All): ").trim().toUpperCase();

        if(!status.equals("AVAILABLE") && !status.equals("RENTED") && !status.equals("SOLD") && !status.equals("UNDER MAINTANCE") && !status.equals("ALL")){
            System.out.println("Invalid property status");
            return;
        }

        //System.out.println("CityZone");
        String zone = input.readNonBlank("City zone ID or All").trim();

        //System.out.println("minPrice");
        double minPrice = input.readDouble("Minimum base rent price: ", 0, Double.MAX_VALUE);

        //System.out.println("maxPrice");
        double maxPrice = input.readDouble("Maximum base rent price: ", minPrice, Double.MAX_VALUE);

        //System.out.println("min Rooms");
        int minRooms = input.readInt("Minimum amount of rooms: ", 0, 1000);

        //System.out.println("min Bathrooms");
        int minBathrooms = input.readInt("Minimum amount of bathrooms: ", 0, 1000);

        //System.out.println("min Area (m2): ");
        int minArea = input.readInt("Minimum area in square meters: ", 0, 10000000);

        //think if isEMpty any of the variables
        String appliedFilters = "Property type: " + type + "\n" + "Availability status: " + status + "\n"+ "CityZone" + zone + "\n" + "minPrice" + minPrice + "\n" + "maxPrice" + maxPrice + "\n"+ "min Rooms" + minRooms + "\n" + "min Bathrooms" + minBathrooms + "\n" + "min Area (m2): " + minArea + "\n";

        System.out.println("Selected Filters: " + appliedFilters);
        //System.out.println("Confirm Search? (Y/N)");
        String confirmation = input.readNonBlank("Confirm Search? (Y/N)");
        
        //maybe change to .equalsIgnoreCase("N")
        if(!confirmation.trim().equalsIgnoreCase("Y")){
            System.out.println("Search cancelled");
            return;
        }
        //display the resukts again
        System.out.println("---Report Results---");
        System.out.println("Applied Filters: " + appliedFilters);
        System.out.println("-----------------------------------");

        boolean foundAny = false;

        for(Property p : properties){
            if(p ==null || p.getPropertyStatus() == null){continue;}
            
            String pType, id, pZone;
            int pRooms, pBathrooms, pArea, pPrice;

            if(p instanceof House h){
                pType = "House";
                id = h.getHouseID();

                if(h.getZoneID() == null){continue;}

                pZone = h.getZoneID().getZoneID();
                pRooms = h.getTotalRooms();
                pBathrooms = h.getTotalBathrooms();
                pArea = h.getSquareMetersArea();
                pPrice = h.getBaseRentPrice();

            }else if(p instanceof Apartment a){
                pType = "Apartment";
                id = a.getBuildingName() + " #" + a.getUnitNumber();
                
                if(a.getCityZone() == null){
                    continue;
                }

                pZone = a.getCityZone().getZoneID();
                pRooms = a.getTotalRooms();
                pBathrooms = a.getTotalBathrooms();
                pArea = a.getSquareMetersArea();
                pPrice = a.getBaseRentPrice();
            }else{continue;}

            if(!pType.equals("All") && !pType.equalsIgnoreCase(type)) continue;

            if(!status.equals("ALL") && !p.getPropertyStatus().name().equals(status)){continue;}

            if(!zone.equalsIgnoreCase("All") && !pZone.equalsIgnoreCase(zone)) continue;
            if(pPrice < minPrice || pPrice > maxPrice) continue;
            
            if(pRooms < minRooms)continue;
            if(pBathrooms < minBathrooms) continue;
            if(pArea < minArea) continue;

            foundAny = true;
            System.out.println(pType + " | " + id + " | " + p.getPropertyStatus() + " | " + pZone + " | " + pRooms + " | " + pBathrooms + " | " + pArea + " | " + pPrice);

        }
        if(!foundAny){
            System.out.println("No properties match your selected filters");
        }
    }


}