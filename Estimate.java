package Model;

public class Estimate{
    private double suggestedRent;
    private double zoneRentRateLow;
    private double zoneRentRateHigh;
    private double managementCosts;
    private double maintenanceCosts;
    private double ownerNetIncome;

    public Estimate(double suggestedRent, double zoneRentRateLow, double zoneRentRateHigh, double managementCosts, double maintenanceCosts, double ownerNetIncome){
        this.suggestedRent = suggestedRent;
        this.zoneRentRateLow =zoneRentRateLow;
        this.zoneRentRateHigh = zoneRentRateHigh;
        this.managementCosts = managementCosts;
        this.maintenanceCosts = maintenanceCosts;
        this.ownerNetIncome = ownerNetIncome;
    }

    public void calculateOwnerNetIncome(){
        this.ownerNetIncome = this.suggestedRent - (this.managementCost + this.maintenanceCosts);
    }

    public boolean linkToProperty(){
        if(property != null){
            this.property = property;
            return true;
        }
        return false;
    }

    public double getSuggestedRent(){
        return suggestedRent;
    }

    public void setSuggestedRent(){
        this.suggestedRent = suggestedRent;
        calculateOwnerIncome();
    }

    public double getZoneRentRateLow(){
        return zoneRentRateLow;
    }
    public void setZoneRentRateLow(double zoneRentRateLow){
        this.zoneRentRateLow = zoneRentRateLow;
    }

    public double getZoneRentRateHigh(){
        return zoneRentRateHigh;
    }
    public void setZoneRentRateHigh(double zoneRentRateHigh){
        this.zoneRentRateHigh = zoneRentRateHigh;
    }

    public double getManagementCosts{
        return managementCosts;
    }
    public void setManagementCosts(double managementCosts){
        this.managementCosts = managementCosts;
    }

    public double getMaintenanceCosts(){
        return maintenanceCosts;
    }
    public void setMaintenanceCosts(double maintenanceCosts){
        this.maintenanceCosts = maintenanceCosts;
    }

    public double getOwnerNetIncome(){
        return ownerNetIncome;
    }
    public void setOwnerNetIncome(double ownerNetIncome){
        this.ownerNetIncome = ownerNetIncome;
    }
    public String toString(){
        return "Estimate:" +
        "suggestedRent = " + suggestedRent + "\n" +
        "Zone Rent Rate (Low): "
    }
}