package model;

//Building extends property
public class House extends Property{
    private CityZone zoneID;
    private String houseID;
    private String ownerID;
    private Integer constructionYear;
    private Integer squareMetersArea;
    private Integer totalFloors;
    private Integer totalRooms;
    private Integer totalBathrooms;
    private Integer baseRentPrice;
    
    //constructors
    public House(String streetAddress, PropertyStatus propertyStatus, CityZone zoneID, String houseID, String ownerID, Integer constructionYear, Integer squareMetersArea, Integer totalFloors, Integer totalRooms,Integer totalBathrooms, Integer baseRentPrice){
        super(streetAddress, propertyStatus);
        if(zoneID == null){
            throw new IllegalArgumentException("Zone ID cannot be empty");
        }
        if(houseID == null || houseID.isEmpty()){
            throw new IllegalArgumentException("House ID cannot be empty");
        }
        if(ownerID == null || ownerID.isEmpty()){
            throw new IllegalArgumentException("Owner ID cannot be empty");
        }
        if(constructionYear == null){
            throw new IllegalArgumentException("Construction year cannot be empty");
        }
        if(squareMetersArea == null){
            throw new IllegalArgumentException("Square meters area cannot be empty");
        }
        if(totalFloors == null){
            throw new IllegalArgumentException("Total floors cannot be empty");
        }
        if(totalRooms == null){
            throw new IllegalArgumentException("Total rooms cannot be empty");
        }
        if(totalBathrooms == null){
            throw new IllegalArgumentException("Total bathrooms cannot be empty");
        }
        if(baseRentPrice == null){
            throw new IllegalArgumentException("Base rent price cannot be empty");
        }
        this.zoneID = zoneID;
        this.houseID = houseID;
        this.ownerID = ownerID;
        this.constructionYear = constructionYear;
        this.squareMetersArea = squareMetersArea;
        this.totalFloors = totalFloors;
        this.totalRooms = totalRooms;
        this.totalBathrooms = totalBathrooms;
        this.baseRentPrice = baseRentPrice;
    }   
    
    //getters
    public CityZone getZoneID(){
        return this.zoneID;
    }
    public String getHouseID(){
        return this.houseID;
    }
    public String getOwnerID(){
        return this.ownerID;
    }
    public String getStreetAddress(){
        return this.streetAddress;
    }
    public Integer getConstructionYear(){
        return this.constructionYear;
    }
    public Integer getSquareMetersArea(){
        return this.squareMetersArea;
    }
    public Integer getTotalFloors(){
        return this.totalFloors;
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
     public void setZoneID(CityZone zoneID){
        if(zoneID == null){
            throw new IllegalArgumentException("Zone ID cannot be empty");
        }
        this.zoneID = zoneID;
    }
    public void setHouseID(String houseID){
        if(houseID == null || houseID.isEmpty()){
            throw new IllegalArgumentException("House ID cannot be empty");
        }
        this.houseID = houseID;
    }
    public void setOwnerID(String ownerID){
        this.ownerID = ownerID;
    }
    public void setStreetAddress(String streetAddress){
        if(streetAddress == null || streetAddress.isEmpty()){
            throw new IllegalArgumentException("Street Adrress can not be empty");
        }
        
        this.streetAddress = streetAddress;
    }
    public void setConstructionYear(Integer constructionYear){
        if(constructionYear == null){
            throw new IllegalArgumentException("Construction year cannot be empty");
        }
        this.constructionYear = constructionYear;
    }
    public void setSquareMetersArea(Integer squareMetersArea){
        if(squareMetersArea == null){
            throw new IllegalArgumentException("Square meters area cannot be empty");
        }
        this.squareMetersArea = squareMetersArea;
    }
    public void setTotalFloors(Integer totalFloors){
        if(totalFloors == null){
            throw new IllegalArgumentException("Total floors cannot be empty");
        }
        this.totalFloors = totalFloors;
    }
    public void setTotalRooms(Integer totalRooms){
        if(totalRooms == null){
            throw new IllegalArgumentException("Total rooms cannot be empty");
        }
        this.totalRooms = totalRooms;
    }
    public void setTotalBathrooms(Integer totalBathrooms){
        if(totalBathrooms == null){
            throw new IllegalArgumentException("Total bathrooms cannot be empty");
        }
        this.totalBathrooms = totalBathrooms;
    } 
    public void setBaseRentPrice(Integer baseRentPrice){
        if(baseRentPrice == null){
            throw new IllegalArgumentException("Base rent price cannot be empty");
        }
        this.baseRentPrice = baseRentPrice;
    }


    
}