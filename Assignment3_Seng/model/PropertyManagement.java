//FR-09
package model;
import java.util.Iterator;
import java.util.Map;

public class PropertyManagement {

    private PropertyManagement(){}

     private static boolean hasText(String value) {
        return value != null && !value.isBlank();
    }

    public static Property findProperty(RealEstateCompany company, String propertyID) {

        if (company == null || propertyID == null || propertyID.trim().isEmpty()) {
            return null;
        }
        String id = propertyID.trim();
        
        if (company.properties != null) {
            Property property = company.properties.get(id);

            if (property != null) {
                return property;
            }
        }

        if (company.houses != null) {
            House house = company.houses.get(id);

            if (house != null) {
                return house;
            }
        }

        //Apartment ID must use buildingName#unitNumber
        int separator = id.lastIndexOf('#');

        if(separator <= 0 || separator == id.length() -1){return null;}
        //splits String into two; couldn't think how to do that differently
        String buildingName = id.substring(0, separator);
        String unitNumber = id.substring(separator + 1);

        if (company.buildings == null) {
            return null;
        }

        Building building = company.buildings.get(buildingName);

            if (building == null || building.getApartments() == null) {
                return null;
            }

        return building.getApartments().get(unitNumber);
    }
    public static void displayProperty(Property property) {

        if (property == null) {
            System.out.println("Property not found.");
            return;
        }

        System.out.println("\n========== PROPERTY DETAILS ==========");
        System.out.println("Property ID: " + getPropertyID(property));
        System.out.println("Address: " + property.getStreetAddress());
        System.out.println("Type: " + property.getPropertyType());
        System.out.println("Status: " + property.getPropertyStatus());

        if (property instanceof House house) {
            System.out.println("Owner ID: " + house.getOwnerID());
                        System.out.println("Construction Year: "
                    + house.getConstructionYear());
            System.out.println("Area: "
                    + house.getSquareMetersArea() + " m2");
            System.out.println("Total Floors: " + house.getTotalFloors());
            System.out.println("Total Rooms: " + house.getTotalRooms());
            System.out.println("Total Bathrooms: "
                    + house.getTotalBathrooms());
            System.out.println("Base Rent Price: "
                    + house.getBaseRentPrice());

        } else if (property instanceof Apartment apartment) {
            System.out.println("Owner ID: " + apartment.getOwnerID());
            System.out.println("Building: " + apartment.getBuildingName());
            System.out.println("Unit Number: " + apartment.getUnitNumber());
            System.out.println("Floor Number: "
                    + apartment.getFloorNumber());
            System.out.println("Area: "
                    + apartment.getSquareMetersArea() + " m2");
            System.out.println("Total Rooms: " + apartment.getTotalRooms());
            System.out.println("Total Bathrooms: "
                    + apartment.getTotalBathrooms());
            System.out.println("Base Rent Price: "
                    + apartment.getBaseRentPrice());
        }

        System.out.println("======================================");
    }
    private static void removeFromProperties(RealEstateCompany company, Property property) {
        if (company == null
                || company.properties == null
                || property == null) {
            return;
        }

        String propertyID = null;

        for (Map.Entry<String, Property> entry : company.properties.entrySet()) {

            if (entry.getValue() == property) {
                propertyID = entry.getKey();
                break;
            }
        }

        if (propertyID != null) {
            company.properties.remove(propertyID);
        }
    }
    
    public static String modifyProperty(RealEstateCompany company, String propertyID, String streetAddress, String zoneID, Integer constructionYear, Integer squareMetersArea, Integer totalFloors, Integer totalRooms, Integer totalBathrooms, Integer baseRentPrice, Integer floorNumber){
        Property property = findProperty(company, propertyID);

        if(property == null){
            return "Property does not exist, it is in the active property registry";
        }

        if(streetAddress != null && streetAddress.trim().isEmpty()){
            return "Street Address can not be empty";
        }

        // if (company == null || !hasText(propertyID)) {
        //     return "Invalid company or property ID.";
        // }

        CityZone newZone = null;

        if (zoneID !=null) {
            if (zoneID.trim().isEmpty() || company.zoneIDs == null || !company.zoneIDs.containsKey(zoneID)){
                return "The specified city zone does not exist";
            }
            newZone = company.zoneIDs.get(zoneID.trim());
        }

        if (squareMetersArea != null && squareMetersArea <= 0) {
            return "Area must be greater than zero.";
        }

        if (totalRooms != null && totalRooms <= 0) {
            return "Number of rooms must be greater than zero.";
        }

        if (totalBathrooms != null && totalBathrooms < 0) {
            return "Number of bathrooms cannot be negative.";
        }

        if (baseRentPrice != null && baseRentPrice < 0) {
            return "Base rent cannot be negative.";
        }

         if (property instanceof House house) {

            if (constructionYear != null && constructionYear <= 0){
                    return "Construction year must be greater than zero.";
                }
                if(constructionYear < 1800 || constructionYear > java.time.Year.now().getValue()){
                    return"Construction year is invalid";
                }
                if (totalFloors <= 0) {
                    return "Number of floors must be greater than zero.";
                }
                if(floorNumber != null){
                    return"Floor number is not an editable house field.";
                }
        }else if (property instanceof Apartment) {
            if (floorNumber != null && floorNumber < 0) {
                return "Floor number cannot be negative.";
            }
            if (constructionYear != null || totalFloors != null) {
                return "Construction year and total floors are not apartment fields";
            }
        }else{
            return "Wrong property type";
        }
            if (streetAddress != null) {
                property.setStreetAddress(streetAddress.trim());
            }

        if (property instanceof House house) {
            if (newZone != null) {
                house.setZoneID(newZone);
            }
            if (constructionYear != null) {
                house.setConstructionYear(constructionYear);
            }
            if (squareMetersArea != null) {
                house.setSquareMetersArea(squareMetersArea);
            }

            if (totalRooms != null) {
                house.setTotalRooms(totalRooms);
            }
            if (totalFloors != null) {
                house.setTotalFloors(totalFloors);
            }

            if (totalBathrooms != null) {
                house.setTotalBathrooms(totalBathrooms);
            }
            if (baseRentPrice != null) {
                house.setBaseRentPrice(baseRentPrice);
            }
        }else if (property instanceof Apartment apartment) {
            if (newZone != null) {
                apartment.setCityZone(newZone);
            }
            if (squareMetersArea != null) {
                apartment.setSquareMetersArea(squareMetersArea);
            }

            if (totalRooms != null) {
                apartment.setTotalRooms(totalRooms);
            }

            if (totalBathrooms != null) {
                apartment.setTotalBathrooms(totalBathrooms);
            }
            if (floorNumber != null) {
                apartment.setFloorNumber(floorNumber);
            }

            if (baseRentPrice != null) {
                apartment.setBaseRentPrice(baseRentPrice);
            }
        }
        return "Property" + getPropertyID(property) + " information updated successfully.";
    }

    public static String deleteProperty(RealEstateCompany company, String propertyID, boolean confirmed){
        if (company == null || !hasText(propertyID)) {
            return "Invalid company or property ID.";
        }

        Property property = findProperty(company, propertyID);

        if (property == null) {
            return "Property not found.";
        }

        if (!confirmed) {
            return "Property deletion cancelled.";
        }

        if (property.getPropertyStatus() == PropertyStatus.RENTED || property.getPropertyStatus() == PropertyStatus.SOLD) {
            return "Cannot delete a rented or sold property.";
        }

        String id = getPropertyID(property);

        removeFromOwnerRecords(company, property);

        if (property instanceof House house && company.houses != null) {
                company.houses.remove(house.getHouseID());
            }
        if (property instanceof Apartment apartment) {
            removeApartmentFromBuilding(company, apartment);
        }   
            // Remove the house from its owner's records.
            if (company.properties != null) {
                java.util.Iterator<Map.Entry<String, Property>> iterator = company.properties.entrySet().iterator();
                while(iterator.hasNext()){
                    Map.Entry<String, Property> entry = iterator.next();
                    if(entry.getValue() == property){
                        iterator.remove();
                    }
                }
            }
        //removeFromProperties(company, property);

        return "Property deleted successfully.";
    }
    private static void removeFromOwnerRecords(RealEstateCompany company, Property property){
        if (company.owners == null) {
            return;
        }

        if (property instanceof House house) {
            PropertyOwner owner = company.owners.get(house.getOwnerID());
            if (owner != null && owner.getHouses() != null) {
                owner.getHouses().remove(house.getHouseID());
            }
        } else if (property instanceof Apartment apartment) {
            PropertyOwner owner = company.owners.get(apartment.getOwnerID());

             if (owner != null && owner.getBuildings() != null) {
                Building ownerBuilding = owner.getBuildings().get(apartment.getBuildingName());

                if (ownerBuilding != null && ownerBuilding.getApartments() != null){
                    ownerBuilding.getApartments().remove(apartment.getUnitNumber());

                    if(ownerBuilding.getApartments().isEmpty()){
                        owner.getBuildings().remove(apartment.getBuildingName());
                    }                
                }
            }
        }
    }

    private static void removeApartmentFromBuilding(RealEstateCompany company, Apartment apartment){
        if (company.buildings == null) {
            return;
        }

        String buildingName = apartment.getBuildingName();
        Building building = company.buildings.get(buildingName);

        if (building == null || building.getApartments() == null) {
            return;
        }

        building.getApartments().remove(apartment.getUnitNumber());

        if (building.getApartments().isEmpty()) {
            company.buildings.remove(buildingName);
        }
    }

    public static String getPropertyID(Property property){
        if (property == null) {
            return null;
        }

        if (property instanceof House house) {
            return house.getHouseID();
        }

        if (property instanceof Apartment apartment) {
            return apartment.getBuildingName() + "#" + apartment.getUnitNumber();
        }
        return property.getPropertyId();
    }
    private static String zoneID(CityZone zone){
        return zone == null ? "Unknown" : zone.getZoneID();
    }

}

