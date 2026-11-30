package model;

import java.time.LocalDate;

public class CityZone {
    private String zoneID;
    private double rentRatePerSquareMeter;
    private LocalDate rateLastUpdated;

    public CityZone(String zoneID, double rentRatePerSquareMeter){
        this.zoneID = zoneID;
        this.rentRatePerSquareMeter = rentRatePerSquareMeter;
    }

    public CityZone(String zoneID){
        this.zoneID = zoneID;
    }

    // public CityZone(String zoneID, double rentRatePerSquareMeter){
    //     this.zoneID = zoneID;
    //     this.rentRatePerSquareMeter = rentRatePerSquareMeter;
    //     this.rateLastUpdated = LocalDate.now();
    // }
    public CityZone(String zoneID, double rentRatePerSquareMeter, LocalDate rateLastUpdated){
        if(zoneID == null || zoneID.isBlank()){
            throw new IllegalArgumentException("Zone ID can not be empty");
        }
        if(rentRatePerSquareMeter < 0){
            throw new IllegalArgumentException("Rent rate can not be negative");
        }
        if(rateLastUpdated == null){
            throw new IllegalArgumentException("Update Date can not be null");
        }
        this.zoneID = zoneID;
        this.rentRatePerSquareMeter = rentRatePerSquareMeter;
        this.rateLastUpdated = rateLastUpdated;
    }
    // public CityZone(String zoneID){
    //     this(zoneID, 0.0, LocalDate.now());
    // }

    //getters
    public String getZoneID(){
        return this.zoneID;
    }
    public double getRentRatePerSquareMeter(){
        return this.rentRatePerSquareMeter;
    }

    public LocalDate rateLastUpdated(){
        return rateLastUpdated;
    }
    //setters
    public void setZoneID(String zoneID){
        this.zoneID = zoneID;
    }
    public void setRentRatePerSquareMeter(double rentRatePerSquareMeter){
        this.rentRatePerSquareMeter = rentRatePerSquareMeter;
    }
    public void setRateLastUpdated(LocalDate date){
        if(date == null){
            throw new IllegalArgumentException("Update date can not be null");
        }
        this.rateLastUpdated = date;
    }
}
