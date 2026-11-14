package Model;

public class Building{
    private String buildingID;
    //see multiplicity at slides 19
    private CityZone locationZone;
    private List<Apartment> apartments;

    public Building(String id, CityZone zone){
        this.buildingID = id;
        this.locationZone = zone;
        this.apartments = new ArrayList<>();
    }
}