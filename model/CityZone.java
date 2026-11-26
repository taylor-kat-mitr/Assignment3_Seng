package model;


public class CityZone {
    private String zoneID;
    private double rentRatePerSquareMeter;

    public CityZone(String zoneID, double rentRatePerSquareMeter){
        this.zoneID = zoneID;
        this.rentRatePerSquareMeter = rentRatePerSquareMeter;
    }

    public CityZone(String zoneID){
        this.zoneID = zoneID;
    }

    //getters
    public String getZoneID(){
        return this.zoneID;
    }
    public double getRentRatePerSquareMeter(){
        return this.rentRatePerSquareMeter;
    }

    //setters
    public void setZoneID(String zoneID){
        this.zoneID = zoneID;
    }
    public void setRentRatePerSquareMeter(double rentRatePerSquareMeter){
        this.rentRatePerSquareMeter = rentRatePerSquareMeter;
    }
}
