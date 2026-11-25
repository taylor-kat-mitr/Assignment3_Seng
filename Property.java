package Model;

public static class Property{
    protected String propertyId;
    protected String streetAddress;

    protected String squareMetersArea;
    protected int totalRooms;
    protected int totalBathrooms;
    protected PropertyStatus status;
    protected String zone;

    protected String postalCode;
    protected String propertyType;

    protected RecordStatus recordStatus = RecordStatus.ACTIVE // for now, because I am not sure if setRecordStatus operates correctly

    private List<OwnershipRecord> ownershipRecords = new ArrayList<>();

    protected Property(String propertyId, String streetAddress, String squareMetersArea, int totalRooms, int totalBathrooms, PropertyStatus status, String zone, String postalCode, String propertyType){
        this.propertyId = propertyId;
        this.streetAddress = streetAddress;
        this.squareMetersArea = squareMetersArea;
        this.totalRooms = totalRooms;
        this.totalBathrooms = totalBathrooms;
        this.status = status;
        this.zone = zone;
        this.postalCode = postalCode;
//!!! Check the propetryType implementation
        this.propertyType = propertyType;
        }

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
    public String getZone(){
        return zone;
    }

    public String getPostalCode(){
        return postalCode;
    }
    public String getPropertyType(){
        return propertyType;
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
    public void setZone(String zone){
        this.zone = zone;
    }
    public void postalCode(String postalCode){
        this.postalCode =postalCode;
    }
    public void setpropertyType(String propertyType){
        this.propertyType = propertyType;
    }

    public boolean validate(){
        return propertyId != null && !propertyId.isBlank()
        && streetAddress != null && !streetAddress.isBlank()
        && squareMetersArea > 0
        && totalRooms >= 0
        && totalBathrooms >= 0;
    }
}
 