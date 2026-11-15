package Model;
//????? or does property extends building
public class Building extends Property{
    private String buildingId;
    //see multiplicity at slides 19
    private CityZone locationZone;
    private List<Apartment> apartments;

    public Building(String id, CityZone zone){
        this.buildingId = id;
        this.locationZone = zone;
        this.apartments = new ArrayList<>();
    }

    //getters

    public List<Apartment> getApartments(){
        return new ArrayList<>(apartments);
    }

    public void addApatment(Apartment apartment){
        if (apartment != null && !apartments.contains(apartment)){
            apartments.add(apartment);
        }
    }

    public void removeApartment(Apartment apartment){
        apartments.remove(apartment);
    }

    public String getBuildingId(){
        return buildingId;
    }
    //setters
    public void setBuildingId(String buildingId){
        this.buildingId = buildingId;
    }

    public void setApartments(List<Apartment> apartment){
        this.apartments.clear();
        if(apartments != null){
            this.apartments.addAll(apartments);
        }
    }
}
