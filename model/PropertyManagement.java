//FR-09
package model;
import java.util.Map;

public class PropertyManagement {
     private static boolean hasText(String value) {
        return value != null && !value.isBlank();
    }

    private static Property findProperty(RealEstateCompany company,String propertyID) {

        if (company == null || !hasText(propertyID)) {
            return null;
        }

        if (company.houses != null
                && company.houses.containsKey(propertyID)) {

            return company.houses.get(propertyID);
        }

        if (company.buildings != null && propertyID.contains("#")) {

            String[] parts = propertyID.split("#", 2);

            if (parts.length != 2) {
                return null;
            }

            Building building = company.buildings.get(parts[0]);

            if (building != null && building.getApartments() != null) {
                return building.getApartments().get(parts[1]);
            }
        }

        return null;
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
        if (company == null || !hasText(propertyID)) {
            return "Invalid company or property ID.";
        }

        Property property = findProperty(company, propertyID);

        if (property == null) {
            return "Property not found.";
        }

        CityZone newZone = null;

        if (hasText(zoneID)) {

            if (company.zoneIDs == null) {
                return "City zone records are unavailable.";
            }

            newZone = company.zoneIDs.get(zoneID);

            if (newZone == null) {
                return "City zone not found.";
            }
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

            if (constructionYear != null) {

                if (constructionYear <= 0) {
                    return "Construction year must be greater than zero.";
                }

                house.setConstructionYear(constructionYear);
            }

            if (totalFloors != null) {

                if (totalFloors <= 0) {
                    return "Number of floors must be greater than zero.";
                }

                house.setTotalFloors(totalFloors);
            }

            if (newZone != null) {
                house.setZoneID(newZone);
            }

            if (squareMetersArea != null) {
                house.setSquareMetersArea(squareMetersArea);
            }

            if (totalRooms != null) {
                house.setTotalRooms(totalRooms);
            }

            if (totalBathrooms != null) {
                house.setTotalBathrooms(totalBathrooms);
            }

            if (baseRentPrice != null) {
                house.setBaseRentPrice(baseRentPrice);
            }
        }else if (property instanceof Apartment apartment) {

            if (floorNumber != null) {

                if (floorNumber < 0) {
                    return "Floor number cannot be negative.";
                }

                apartment.setFloorNumber(floorNumber);
            }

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

            if (baseRentPrice != null) {
                apartment.setBaseRentPrice(baseRentPrice);
            }
        }

        if (hasText(streetAddress)) {
            property.setStreetAddress(streetAddress);
        }

        return "Property information updated successfully.";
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

        if (property instanceof House house) {

            if (company.houses != null) {
                company.houses.remove(house.getHouseID());
            }

            // Remove the house from its owner's records.
            if (company.owners != null) {

                for (PropertyOwner owner : company.owners.values()) {

                    if (owner != null && owner.getHouses() != null) {
                        owner.getHouses().remove(house.getHouseID());
                    }
                }
            }
        }else if (property instanceof Apartment apartment) {

            String buildingName = apartment.getBuildingName();

            Building building = (company.buildings == null) ? null : company.buildings.get(buildingName);

            if (building != null && building.getApartments() != null) {
                building.getApartments().remove(apartment.getUnitNumber());

                if (building.getApartments().isEmpty()) {

                    company.buildings.remove(buildingName);

                    if (company.owners != null) {

                        for (PropertyOwner owner : company.owners.values()) {

                            if (owner != null && owner.getBuildings() != null) {
                                owner.getBuildings().remove(buildingName);
                            }
                        }
                    }
                }
            }
        }
        removeFromProperties(company, property);

        return "Property deleted successfully.";
    }

}

