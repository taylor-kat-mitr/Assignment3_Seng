package model;

public class Property{
    protected String propertyID;
    protected String streetAddress;
    protected String city;
    protected String postalCode;
    protected String propertyType;
    protected PropertyStatus propertyStatus;

    public Property(String streetAddress, PropertyStatus propertyStatus){
        if(streetAddress == null || streetAddress.isEmpty()){
            throw new IllegalArgumentException("Street address cannot be empty");
        }
        if(propertyStatus == null){
            throw new IllegalArgumentException("Property status cannot be blank");
        }
        this.streetAddress = streetAddress;
        this.propertyStatus = propertyStatus;
    }

    public Property(String propertyID, String streetAddress, String city, String postalCode, String propertyType, PropertyStatus propertyStatus){
        if(propertyID == null || propertyID.isEmpty()){
            throw new IllegalArgumentException("Property ID cannot be empty");
        }
        if(streetAddress == null || streetAddress.isEmpty()){
            throw new IllegalArgumentException("Street Address cannot be empty");
        }
        if(city == null || city.isEmpty()){
            throw new IllegalArgumentException("City cannot be empty");
        }
        if(postalCode == null || postalCode.isEmpty()){
            throw new IllegalArgumentException("Postal Code cannot be empty");
        }
        if(propertyType == null || propertyType.isEmpty()){
            throw new IllegalArgumentException("Property type cannot be empty");
        }
        if(propertyStatus == null){
            throw new IllegalArgumentException("Record status cannot be empty");
        }
        this.propertyID = propertyID;
        this.streetAddress = streetAddress;
        this.city = city;
        this.postalCode = postalCode;
        this.propertyType = propertyType;
        this.propertyStatus = propertyStatus;
    }
    //getters
    public String getPropertyId(){
        return this.propertyID;
    }
    public String getStreetAddress(){
        return this.streetAddress;
    }
    public String getCity(){
        return this.city;
    }
    public String getPostalCode(){
        return this.postalCode;
    }
    public String getPropertyType(){
        return this.propertyType;
    }
    public PropertyStatus getPropertyStatus(){
        return this.propertyStatus;//was this.
    }

    //setters
    //sets a record status by an administrator
    //requireNonNull might help not use try-catch, but not sure 
    public void setRecordStatus(PropertyStatus status){
        this.propertyStatus = status;
    }
    public void setPropertyId(String propertyID){
        this.propertyID = propertyID;
    }
    public void setStreetAddress(String streetAddress){
        this.streetAddress = streetAddress;
    }
    public void setCity(String city){
        this.city = city;
    }
    public void setPostalCode(String postalCode){
        this.postalCode = postalCode;
    }
    public void setPropertyType(String propertyType){
        this.propertyType = propertyType;
    }
    public void setPropertyStatus(PropertyStatus propertyStatus){
        this.propertyStatus = propertyStatus;
    }
}
