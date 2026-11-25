package Model;

import java.time.LocalDate;

public class CityZone{
    private String zoneId;
    private String zoneName;
    private double rentRatePerSquareMeter;
    private String description;
    private LocalDate effectiveDate;
    private LocalDate expiryDate;

    public CityZone(String zoneId, String zoneName, double rentRatePerSquareMeter, String description, LocalDate effectiveDate, LocalDate expiryDate){
        this.zoneId = zoneId;
        this.zoneName =zoneName;
        this.rentRatePerSquareMeter =rentRatePerSquareMeter;
        this.description = description;
        this.effectiveDate = effectiveDate;
        this.expiryDate = expiryDate;
    }

    public double getCurrentRentRate(){
        LocalDate today = LocalDate.now();
        //check if rate started already or no
        if(effectiveDate != null && today.isBefore(effectiveDate)){
            return 0.0;
        }
        //check if expired
        if(expiryDate != null && today.isAfter(expiryDate)){
            return 0.0;
        }
        return rentRatePerSquareMeter;
    }
    public boolean isActive(){
        return getCurrentRentRate()> 0.0;
    }

    public boolean isActive(LocalDate date){
        Objects.requireNoNull(date, "Fate can not be null");
        if(effectiveDate != null && date.isBefore(effectiveDate)){
            return false;
        }
        return 

    public String getZoneId(){
        return zoneId;
    }
    public void setZoneId(String zoneId){
        this.zoneId = zoneId;
    }

    public  String getZoneName(){
        return zoneName;
    }
    public void setZoneName(String zoneName){
        this.zoneName = zoneName;
    }

    public double getRentRatePerSquareMeter(){
        return rentRatePerSquareMeter;
    }
    public void setRentRatePerSquareMeter(double rentRatePerSquareMeter){
        if(rentRatePerSquareMeter == null || rentPerSquareMeter < 0){
            throw new IllegalArgumentException("Rent rate can not be null or negative number");
        }
        this.rentRatePerSquareMeter = rentRatePerSquareMeter;
    }

    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description = description; 
    }

    public LocalDate getEffectiveDate(){
        return effectiveDate;
    }
    public void setEffectiveDate(LocalDate effectiveDate){
        this.effectiveDate = effectiveDate;
    }

    public LocalDate getExpiryDate(){
        return expiryDate;
    }
    public void setExpiryDate(LocalDate expiryDate){
        this.expiryDate = expiryDate;
    }
}