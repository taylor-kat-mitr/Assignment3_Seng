package model;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

public class registerProperty{
    private String streetAddress;
    private String zoneID;
    private String houseID;
    private int constructionYear;
    private int squareMetersArea;
    private int totalFloors;
    private int totalRooms;
    private int totalBathrooms;
    private int basePrice;
    private String buildingName;
    private String buildingAddress;
    private String unitNumber;
    private int floorNumber;
    private int baseRentPrice;
    private Map<String, House> houses;
    private Map<String, Building> buildings;
    private Map<String, PropertyOwner> owners;

    //constructor for houses
    public registerProperty(Map<String, House> houses, String streetAddress, String zoneID, String houseID, int constructionYear, int squareMetersArea, int totalFloors, int totalRooms, int totalBathrooms, int basePrice){
        this.houses = houses;
        this.streetAddress = streetAddress;
        this.zoneID = zoneID;
        this.houseID = houseID;
        this.constructionYear = constructionYear;
        this.squareMetersArea = squareMetersArea;
        this.totalFloors = totalFloors;
        this.totalRooms = totalRooms;
        this.totalBathrooms = totalBathrooms;
        this.basePrice = basePrice;
    }
    //constructor for buildings
    public registerProperty(Map<String, Building> buildings, String buildingName, String streetAddress, String zoneID, String unitNumber, Integer floorNumber, Integer squareMetersArea,Integer totalRooms,Integer totalBathrooms, Integer baseRentPrice){
        this.buildings = buildings;
        this.buildingName = buildingName;
        this.streetAddress = streetAddress;
        this.zoneID = zoneID;
        this.unitNumber = unitNumber;
        this.floorNumber = floorNumber;
        this.squareMetersArea = squareMetersArea;
        this.totalRooms = totalRooms;
        this.totalBathrooms = totalBathrooms;
        this.baseRentPrice = baseRentPrice;
    }

    public registerProperty(String zoneID){
        this.zoneID = zoneID;
    }
    
    //validates zoneID exists in current set of zoneIDs
    public void verifyZoneID(Map<String, CityZone> zoneIDs, String curZoneID){
        if(zoneIDs.containsKey(curZoneID)){
            return;
        }else{
            throw new IllegalArgumentException("zoneID does not exist in active zone registry");
        }
    }
    //this is the register property for houses
    public Map<String, House> registerTheProperty(Map<String, House> houses, String streetAddress, String zoneID, String houseID, String ownerID, Integer constructionYear, Integer squareMetersArea, Integer totalFloors, Integer totalRooms, Integer totalBathrooms, Integer basePrice){
        House curProperty = new House(streetAddress, PropertyStatus.AVAILABLE, new CityZone(zoneID), houseID, ownerID, constructionYear, squareMetersArea, totalFloors, totalRooms, totalBathrooms, basePrice);
        this.houses.put(houseID, curProperty);
        return this.houses;
    }
    //this is the register property for apartments
    public Map<String, Building> registerTheProperty(String ownerID, Map<String, Building> buildings, String buildingName, String streetAddress, String zoneID, String unitNumber, Integer floorNumber, Integer squareMetersArea, Integer totalRooms, Integer totalBathrooms, Integer baseRentPrice){
        Building curBuilding;
        Map<String, Apartment> curApartments = new HashMap<>();
        if(this.buildings.containsKey(buildingName)){
            curBuilding = this.buildings.get(buildingName);
            curApartments = curBuilding.getApartments();
            curApartments.put(unitNumber, new Apartment(ownerID, buildingName, streetAddress, PropertyStatus.AVAILABLE, new CityZone(zoneID), unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice));
            curBuilding.setApartments(curApartments);
            buildings.put(buildingName, curBuilding);
            return buildings;
        }else{
            curApartments.put(unitNumber, new Apartment(ownerID, buildingName, streetAddress, PropertyStatus.AVAILABLE, new CityZone(zoneID), unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice));
            curBuilding = new Building(curApartments, streetAddress, PropertyStatus.AVAILABLE, buildingName, new CityZone(zoneID), buildingName);
            buildings.put(buildingName, curBuilding);
            return buildings;
        }
    }
    
    //verify fields for house
    public void verifyFields(String ownerID, String streetAddress, String zoneID, String houseID, Integer constructionYear, Integer squareMetersArea, Integer totalFloors, Integer totalRooms, Integer totalBathrooms, Integer basePrice){
        House curProperty = new House(streetAddress, PropertyStatus.AVAILABLE, new CityZone(zoneID), houseID, ownerID, constructionYear, squareMetersArea, totalFloors, totalRooms, totalBathrooms, basePrice);
    }

    //verify fields for apartment
    public void verifyFields(String ownerID, String buildingName, String streetAddress, String zoneID, String unitNumber, Integer floorNumber, Integer squareMetersArea, Integer totalRooms, Integer totalBathrooms, Integer baseRentPrice){
        Apartment curProperty = new Apartment(ownerID, buildingName, streetAddress, PropertyStatus.AVAILABLE, new CityZone(zoneID), unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice);
    }

    //verify OwnerID
    public void verifyOwnerID(String personID, Map<String, PropertyOwner> owners){
        if(owners.containsKey(personID)){
            return;
        }else{
            throw new IllegalArgumentException("Entered personID does not exist in owners");

        }
    }






}
