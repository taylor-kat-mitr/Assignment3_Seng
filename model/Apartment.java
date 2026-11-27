package model;

public class Apartment extends Building{
    private PropertyOwner owner;
    private String unitNumber;
    private Integer floorNumber;
    private Integer squareMetersArea;
    private Integer totalRooms;
    private Integer totalBathrooms;
    private Integer baseRentPrice;
    

    public Apartment(PropertyOwner owner, String buildingName, String streetAddress, PropertyStatus propertyStatus, CityZone cityZone, String unitNumber, Integer floorNumber, Integer squareMetersArea, Integer totalRooms, Integer totalBathrooms, Integer baseRentPrice){
        super(buildingName, streetAddress, propertyStatus);
        
        if(owner == null){
            throw new IllegalArgumentException("Owner cannot be empty");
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
        this.owner = owner;
        this.unitNumber = unitNumber;
        this.floorNumber = floorNumber;
        this.squareMetersArea = squareMetersArea;
        this.totalRooms = totalRooms;
        this.totalBathrooms = totalBathrooms;
        this.baseRentPrice = baseRentPrice;
    }

    //getters
    public PropertyOwner getOwner(){
        return this.owner;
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
    public void setPropertyOwner(PropertyOwner owner){
        this.owner = owner;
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
