package model;

public class Apartment extends Building{
    private String ownerID;
    private String unitNumber;
    private CityZone cityZone;
    private Integer floorNumber;
    private Integer squareMetersArea;
    private Integer totalRooms;
    private Integer totalBathrooms;
    private Integer baseRentPrice;
    

    public Apartment(String ownerID, String buildingName, String streetAddress, PropertyStatus propertyStatus, CityZone cityZone, String unitNumber, Integer floorNumber, Integer squareMetersArea, Integer totalRooms, Integer totalBathrooms, Integer baseRentPrice){
        super(buildingName, streetAddress, propertyStatus);
        
        if(ownerID == null || ownerID.isEmpty()){
            throw new IllegalArgumentException("Owner ID cannot be empty");
        }
        if(cityZone == null){
            throw new IllegalArgumentException("City zone cannot be empty");
        }
        if(unitNumber == null || unitNumber.isEmpty()){
            throw new IllegalArgumentException("Unit number cannot be empty");
        }
        if(floorNumber == null){
            throw new IllegalArgumentException("Floor number cannot be empty");
        }
        if(squareMetersArea == null){
            throw new IllegalArgumentException("Square meters area cannot be empty");
        }
        if(totalRooms == null){
            throw new IllegalArgumentException("Total rooms cannot be empty");
        }
        if(totalBathrooms == null){
            throw new IllegalArgumentException("Total bathrooms cannot be empty");
        }
        if (baseRentPrice == null){
            throw new IllegalArgumentException("Base rent price cannot be empty");
        }
        this.ownerID = ownerID;
        this.cityZone = cityZone;
        this.unitNumber = unitNumber;
        this.floorNumber = floorNumber;
        this.squareMetersArea = squareMetersArea;
        this.totalRooms = totalRooms;
        this.totalBathrooms = totalBathrooms;
        this.baseRentPrice = baseRentPrice;
    }

    //getters
    public String getOwnerID(){
        return this.ownerID;
    }
    public CityZone getCityZone(){
        return this.cityZone;
    }
    public String getBuildingName(){
        return this.buildingName;
    }
    public String getStreetAddress(){
        return this.streetAddress;
    }
    public String getUnitNumber(){
        return this.unitNumber;
    }
    public Integer getFloorNumber(){
        return this.floorNumber;
    }
    public Integer getSquareMetersArea(){
        return this.squareMetersArea;
    }
    public Integer getTotalRooms(){
        return this.totalRooms;
    }
    public Integer getTotalBathrooms(){
        return this.totalBathrooms;
    }
    public Integer getBaseRentPrice(){
        return this.baseRentPrice;
    }

    //setters
    public void setOwnerID(String ownerID){
        this.ownerID = ownerID;
    }
    public void setBuildingName(String buildingName){
        this.buildingName = buildingName;
    }
    public void setStreetAddress(String streetAddress){
        this.streetAddress = streetAddress;
    }
    public void setUnitNumber(String unitNumber){
        this.unitNumber = unitNumber;
    }
    public void setFloorNumber(Integer floorNumber){
        this.floorNumber = floorNumber;
    }
    public void setSquareMetersArea(Integer squareMetersArea){
        this.squareMetersArea = squareMetersArea;
    }
    public void setTotalRooms(Integer totalRooms){
        this.totalRooms = totalRooms;
    }
    public void setTotalBathrooms(Integer totalBathrooms){
        this.totalBathrooms = totalBathrooms;
    }
    public void setBaseRentPrice(Integer baseRentPrice){
        this.baseRentPrice = baseRentPrice;
    }
}
