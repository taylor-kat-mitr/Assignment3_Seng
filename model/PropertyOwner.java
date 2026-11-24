package Model;

public class PropertyOwner extends Person{
    private String taxID;

    public PropertyOwner(Stgring id, String name, String tax){
        super(id, name); //check if connects to the constuctor
        this.taxID = tax;
    }
}