package Model;

import java.time.Instant;
import java.time.LocalDate;

public class RentEstimate{
    private String estimateId;
    private double minimumRent;
    private double maximumRent;
    private Instant createdAt;

    public RentEstimate(String estimateId, double minimumRent, double maximumRent, Instant createdAt){
        this.estimateId = estimateId;
        this.minimumRent = minimumRent;
        this.maximumRent = maximumRent;
        this.createdAt = createdAt;
    }

    public RentEstimate(String estimateId, Property property){
        this.estimateId = estimateId;
        this.property = property;
        this.createdAt = Instant.now();
    }

    public String getEstimateId(){
        return estimateId;
    }
    public void setEstimateId(String estimateId){
        this.estimateId = estimateId;
    }

    public double getMinimumRent(){
        return minimumRent;
    }
    public void setMinimumRent(double minimumRent){
        this.minimumRent = minimumRent;
    }

    public double getMaximumRent(){
        return maximumRent;
    }
    public void setMaximumRent(double maximumRent){
        this.maximumRent =maximumRent;
    }

    public Instant getCreatedAt(){
        return createdAt;
    }
    public void setCreatedAt(Instant createdAt){
        this.createdAt =createdAt;
    }

    public void calculateEstimate(){
        if(property == null && cityZone == null){
            throw new IllegalStateException("Property and CityZone must be implemented before calculating Estimate");
        }
        double ratePerSqMeter = 
    }

    public double getZoneBaseRate(String zone){
        if(zone == null) return 15.0; //I googled it said it is a default
    }
}