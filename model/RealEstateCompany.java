package model;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class RealEstateCompany{
    //Compartment 2: Attributes
    private String companyName;
    //private float standardFeePercentage;

    public Map<String, PropertyOwner> owners = new HashMap<>();
    public Map<String, Tenant> tenants = new HashMap<>();
    public Map<String, Building> buildings = new HashMap<>();
    public Map<String, House> houses = new HashMap<>();
    public Map<String, Property> properties = new HashMap<>();
    public Map<String, CityZone> zoneIDs = new HashMap<>();
    //public List<SaleTransaction> sales = new ArrayList<>();

    //Constructor
    public RealEstateCompany(String name){
        this.companyName = name;
    }

    //Getters
    public String getCompanyName(){
        return this.companyName;
    }
    public Map<String, PropertyOwner> getOwners(){
        return this.owners;
    }
    public Map<String, Tenant> getTenants(){
        return this.tenants;
    }
    public Map<String, House> getHouses(){
        return this.houses;
    }
    public Map<String, Building> getBuildings(){
        return this.buildings;
    }
    public Map<String, Property> getProperties(){
        return this.properties;
    }
    public Map<String, CityZone> getZoneIDs(){
        return this.zoneIDs;
    }
    public String getOwnerIDs(){
        StringBuilder ownerList = new StringBuilder();
        this.owners.forEach((ownerID, owner) ->{
            ownerList.append(ownerID).append("\n");
        });
        return ownerList.toString();
    }
    //Setters
    public void setCompanyName(String companyName){
        this.companyName = companyName;
    }
    public void setOwners (Map<String, PropertyOwner> owners){
        this.owners = owners;
    }
    public void setTenants(Map<String, Tenant> tenants){
        this.tenants = tenants;
    }
    public void setHouses(Map<String, House> houses){
        this.houses = houses;
    }
    public void setBuildings(Map<String, Building> buildings){
        this.buildings = buildings;
    }
    public void setProperties(Map<String, Property> properties){
        this.properties = properties;
    }
    public void setZoneIDs(Map<String, CityZone> zoneIDs){
        this.zoneIDs = zoneIDs;
        System.out.println("set zoneIDS in company");
    }

    //registerClient for tenant -first part before confirmation from user
    public registerClient registerClient(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, EmploymentStatus status, int creditScore, String contact){
        registerClient currentRegisterClient = new registerClient(tenants, personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, status, creditScore, contact);
        currentRegisterClient.verifyFields(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, status, creditScore, contact);
        currentRegisterClient.verifyPersonID(personID, false, true);
        
        return currentRegisterClient;
    }
    //registerClient for tenant -second part after confirmation from user
    public void registerClient(registerClient currentRegisterClient, String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, EmploymentStatus status, int creditScore, String contact){
        this.tenants = currentRegisterClient.registerTheClient(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, status, creditScore, contact);
    }

     //registerClient for owner -first part before confirmation from user
    public registerClient registerClient(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, String commissionAgreementRate){
        registerClient currentRegisterClient = new registerClient(owners, personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
        currentRegisterClient.verifyFields(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
        currentRegisterClient.verifyPersonID(personID, true, false);
        
        return currentRegisterClient;
    }
    //registerClient for owner -second part after confirmation from user
    public void registerClient(registerClient currentRegisterClient, String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, String commissionAgreementRate){
        this.owners = currentRegisterClient.registerTheClient(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
    }

//-------calls for register property begin here------
    //verify zoneID exists within current city
    public void verifyZoneID(Map<String, CityZone> zoneIDs, String zoneID){
        registerProperty curRegisterProperty = new registerProperty(zoneID);
        curRegisterProperty.verifyZoneID(zoneIDs, zoneID);
        
    }

    //register property for house - 1st part before ownerID entered/verified
    public registerProperty registerProperty(String streetAddress, String zoneID, String houseID, Integer constructionYear, Integer squareMetersArea, Integer totalFloors, Integer totalRooms, Integer totalBathrooms, Integer basePrice){
        registerProperty curRegisterProperty = new registerProperty(houses, streetAddress, zoneID, houseID, constructionYear, squareMetersArea, totalFloors, totalRooms, totalBathrooms, basePrice);
        curRegisterProperty.verifyFields(streetAddress, zoneID, houseID, constructionYear, squareMetersArea, totalFloors, totalRooms, totalBathrooms, basePrice);
        return curRegisterProperty;
    }
    //register property for house and apartment - 2nd part before confirm registration
    public void verifyPersonID(registerProperty curRegisterProperty, String personID){
        curRegisterProperty.verifyOwnerID(personID, this.owners);
    }
    //register property for house - 3rd part that actually registers house
    public void registerProperty(registerProperty curRegisterProperty, String personID, String streetAddress, String zoneID, String houseID, Integer constructionYear, Integer squareMetersArea, Integer totalFloors, Integer totalRooms,Integer totalBathrooms, Integer basePrice){
        this.houses = curRegisterProperty.registerTheProperty(houses, streetAddress, zoneID, houseID, constructionYear, squareMetersArea, totalFloors, totalRooms, totalBathrooms, basePrice);
    }

    //register property for apartment - 1st part before ownerID entered/verified
    public registerProperty registerProperty(String buildingName, String streetAddress, String zoneID, String unitNumber, Integer floorNumber, Integer squareMetersArea, Integer totalRooms, Integer totalBathrooms, Integer baseRentPrice){
        registerProperty curRegisterProperty = new registerProperty(this.buildings, buildingName, streetAddress, zoneID, unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice);
        curRegisterProperty.verifyFields(buildingName, streetAddress, zoneID, unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice);
        
        return curRegisterProperty;
    }
    //register property for apartment - 3rd part that actually registers apartment
    public void registerProperty(registerProperty curRegisterProperty, Map<String, Building> buildings, String buildingName, String streetAddress, String zoneID, String buildingAddress, String unitNumber, Integer floorNumber, Integer squareMetersArea, Integer totalRooms, Integer totalBathrooms, Integer baseRentPrice){
        this.buildings = curRegisterProperty.registerTheProperty(buildings, buildingName, streetAddress, zoneID, unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice);
    }









  



}
