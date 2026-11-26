package model;
import java.util.List;
import java.util.ArrayList;

//Building extends property
public class House extends Property{
    private CityZone zoneID;
    private String houseID;
    private Integer constructionYear;
    private Integer squareMetersArea;
    private Integer totalFloors;
    private Integer totalRooms;
    private Integer totalBathrooms;
    private Integer baseRentPrice;
    
    //constructors
    public House(String streetAddress, CityZone zoneID, String houseID, Integer constructionYear, Integer squareMetersArea, Integer totalFloors, Integer totalRooms,Integer totalBathrooms, Integer baseRentPrice){
        super(streetAddress);
        if(zoneID == null){
            throw new IllegalArgumentException("Zone ID cannot be empty");
        }
        if(houseID == null || houseID.isEmpty()){
            throw new IllegalArgumentException("House ID cannot be empty");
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
        this.zoneID = zoneID;
    }
    public void setHouseID(String houseID){
        this.houseID = houseID;
    }
    public void setStreetAddress(String streetAddress){
        this.streetAddress = streetAddress;
    }
    public void setConstructionYear(Integer constructionYear){
        this.constructionYear = constructionYear;
    }
    public void setSquareMetersArea(Integer squareMetersArea){
        this.squareMetersArea = squareMetersArea;
    }
    public void setTotalFloors(Integer totalFloors){
        this.totalFloors = totalFloors;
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