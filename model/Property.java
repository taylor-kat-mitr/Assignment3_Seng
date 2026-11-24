package Model;

enum RecordStatus{
    ACTIVE,
    INACTIVE
}

public static class Property{
    protected String propertyId;
    protected String streetAddress;

    protected String city; //? or to combine with a cityZone?

    protected String postalCode;
    protected String propertyType;

    protected RecordStatus recordStatus = RecordStatus.ACTIVE // for now, because I am not sure if setRecordStatus operates correctly

    //getters
    public String getPropertyId(){
        return propertyId;
    }

    public String getStreetAddress(){
        return streetAddress;
    }

    public String getCity(){
        return city;
    }

    public String getPostalCode(){
        return postalCode;
    }

    public String getPropertyType(){
        return propertyType;
    }

    public RecordStatus getRecordStatus(){
        return recordStatus;//was this.
    }
    //setters
    //sets a record status by an administrator
    //requireNonNull might help not use try-catch, but not sure 
    public void setRecordStatus(RecordStatus status){
        this.recordStatus = Objects.requireNonNull(status);
    }

    public void setPropertyId(String propertyId){
        this.propertyId = propertyId;
    }

    public void setStreetAddress(String streetAddress){
        this.streetAddress = streetAddress;
    }

    public void setCity(String city){
        this.city = city;
    }

    public setPostalCode(String postalCode){
        this.postalCode = postalCode;
    }

    public void setPropertyType(String propertyType){
        this.propertyType = propertyType;
    }
}
