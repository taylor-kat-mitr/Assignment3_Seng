package model;
import java.util.List;
import java.util.ArrayList;

//Building extends property
public class Building extends Property{
    private String buildingId;
    private CityZone zone;
    private String buildingName;
    //see multiplicity at slides 19
    private List<Apartment> apartments = new ArrayList<>();

    //constructor
    public Building(String buildingID, CityZone zone){
        super(streetAddress);
        if(buildingID == null || buildingID.isEmpty()){
            throw new IllegalArgumentException("buildingID cannot be blank");
        }
        if(zone == null){
            throw new IllegalArgumentException("City zone cannot be empty");
        }
        this.buildingId = buildingID;
        this.zone = zone;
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
    public String getBuildingId(){
        return this.buildingId;
    }
    public CityZone getCityZone(){
        return this.zone;
    }
    public List<Apartment> getApartments(){
        return this.apartments;
    }

    //setters
    public void setBuildingId(String buildingId){
        this.buildingId = buildingId;
    }
    public void setCityZone(CityZone zone){
        this.zone = zone;
    }
    
}
