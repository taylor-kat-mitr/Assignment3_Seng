package model;
import java.util.List;
import java.util.ArrayList;

//Building extends property
public class Building extends Property{
    protected String buildingId;
    protected CityZone zone;
    protected String buildingName;
    //see multiplicity at slides 19
    protected List<Apartment> apartments = new ArrayList<>();

    //constructors
    

    public Building(String streetAddress, String buildingID, CityZone zone, String buildingName){
        super(streetAddress);
        if(buildingName == null || buildingName.isEmpty()){
            throw new IllegalArgumentException("Building name cannot be empty");
        }
        if(buildingID == null || buildingID.isEmpty()){
            throw new IllegalArgumentException("buildingID cannot be blank");
        }
        if(zone == null){
            throw new IllegalArgumentException("City zone cannot be empty");
        }
        this.buildingId = buildingID;
        this.zone = zone;
        this.buildingName = buildingName;
    }
    public Building(String buildingName, String streetAddress){
        super(streetAddress);
        if(buildingName == null || buildingName.isEmpty()){
            throw new IllegalArgumentException("Building name cannot be empty");
        }
        this.buildingName = buildingName;
    }
    
    //adds Apartment to buildings apartment list
    public void addApartment(Apartment apartment){
        if (apartments.contains(apartment)){
           throw new IllegalArgumentException("This apartment is already registered");
        }
        apartments.add(apartment);
    }
    
    //removes an apartment from the buildings apartment list
    public void removeApartment(Apartment apartment){
        apartments.remove(apartment);
    }
    
    //getters
    public String getStreetAddress(){
        return this.streetAddress;
    }
    public String getBuildingId(){
        return this.buildingId;
    }
    public CityZone getCityZone(){
        return this.zone;
    }
    public List<Apartment> getApartments(){
        return this.apartments;
    }
    public String getBuildingName(){
        return this.buildingName;
    }

    //setters
    public void setStreetAddress(String streetAddress){
        this.streetAddress = streetAddress;
    }
    public void setBuildingId(String buildingId){
        this.buildingId = buildingId;
    }
    public void setCityZone(CityZone zone){
        this.zone = zone;
    }
    public void setBuildingName(String buildingName){
        this.buildingName = buildingName;
    }
    
}
