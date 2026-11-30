package model;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class RealEstateCompany{
    //Compartment 2: Attributes
    public String companyName;
    //private float standardFeePercentage;

    public Map<String, PropertyOwner> owners = new HashMap<>();
    public Map<String, Tenant> tenants = new HashMap<>();
    public Map<String, Building> buildings = new HashMap<>();
    public Map<String, House> houses = new HashMap<>();
    public Map<String, Property> properties = new HashMap<>();
    public Map<String, CityZone> zoneIDs = new HashMap<>();
    public Map<String, RentalAgreement> rentalAgreements = new HashMap<>();
    
    //public Map<String, SaleTransaction> sales = new HashMap<>();
    //public Map<String, RentEstimator> rentEstimates = new HashMap<>();
    public Map<String, Client> archivedClients = new HashMap<>();
    public List<String> auditLog = new ArrayList<>();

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
    public Map<String, RentalAgreement> getRentalAgreement(){
        return this.rentalAgreements;
    }
    public String getOwnerIDs(){
        StringBuilder ownerList = new StringBuilder();
        this.owners.forEach((ownerID, owner) ->{
            ownerList.append(ownerID).append("\n");
        });
        return ownerList.toString();
    }
    public String getTenantIDs(){
        StringBuilder tenantList = new StringBuilder();
        this.tenants.forEach((tenantID, tenant) ->{
            tenantList.append(tenantID).append("\n");
        });
        return tenantList.toString();
    }
    public String getAvailableHousesAsString(){
        StringBuilder houseList = new StringBuilder();
        this.houses.forEach((HouseID, House) ->{
            if(House.getPropertyStatus() == PropertyStatus.AVAILABLE){
                houseList.append(HouseID).append("\n");
            }
            
        });    

        return houseList.toString();
    }
    public String getAvailableApartmentsAsString(){
        StringBuilder apartmentList = new StringBuilder();
        this.buildings.forEach((buildingName, building) ->{
            building.getApartments().forEach((unitNo, apartment) ->{
                if(apartment.getPropertyStatus() == PropertyStatus.AVAILABLE){
                    apartmentList.append("Building name: "+ buildingName + " unit number: " +  unitNo + "\n");
                }
            });
        });    

        return apartmentList.toString();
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
        
    }
    public void setRentalAgreements(Map<String, RentalAgreement> rentalAgreements){
        this.rentalAgreements = rentalAgreements;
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
    public registerClient registerClient(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, double commissionAgreementRate){
        registerClient currentRegisterClient = new registerClient(owners, personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
        currentRegisterClient.verifyFields(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
        currentRegisterClient.verifyPersonID(personID, true, false);
        
        return currentRegisterClient;
    }
    //registerClient for owner -second part after confirmation from user
    public void registerClient(registerClient currentRegisterClient, String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, double commissionAgreementRate){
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
        curRegisterProperty.verifyFields( streetAddress, zoneID, houseID, "Placeholder", constructionYear, squareMetersArea, totalFloors, totalRooms, totalBathrooms, basePrice);
        return curRegisterProperty;
    }
    //register property for house and apartment - 2nd part before confirm registration
    public void verifyPersonID(registerProperty curRegisterProperty, String personID){
        curRegisterProperty.verifyOwnerID(personID, this.owners);
    }
    //register property for house - 3rd part that actually registers house
    public void registerProperty(registerProperty curRegisterProperty, String ownerID, String streetAddress, String zoneID, String houseID, Integer constructionYear, Integer squareMetersArea, Integer totalFloors, Integer totalRooms,Integer totalBathrooms, Integer basePrice){
        this.houses = curRegisterProperty.registerTheProperty(houses, streetAddress, zoneID, houseID, ownerID, constructionYear, squareMetersArea, totalFloors, totalRooms, totalBathrooms, basePrice);
        this.owners.get(ownerID).setHouses(curRegisterProperty.registerTheProperty(this.owners.get(ownerID).getHouses(), streetAddress, zoneID, houseID, ownerID, constructionYear, squareMetersArea, totalFloors, totalRooms, totalBathrooms, basePrice));


    }

    //register property for apartment - 1st part before ownerID entered/verified
    public registerProperty registerProperty(String buildingName, String streetAddress, String zoneID, String unitNumber, Integer floorNumber, Integer squareMetersArea, Integer totalRooms, Integer totalBathrooms, Integer baseRentPrice){
        registerProperty curRegisterProperty = new registerProperty(this.buildings, buildingName, streetAddress, zoneID, unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice);
        curRegisterProperty.verifyFields("placeholder", buildingName, streetAddress, zoneID, unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice);
        
        return curRegisterProperty;
    }
    //register property for apartment - 3rd part that actually registers apartment
    public void registerProperty(String ownerID, registerProperty curRegisterProperty, Map<String, Building> buildings, String personID, String buildingName, String streetAddress, String zoneID, String unitNumber, Integer floorNumber, Integer squareMetersArea, Integer totalRooms, Integer totalBathrooms, Integer baseRentPrice){
        this.buildings = curRegisterProperty.registerTheProperty(ownerID, buildings, buildingName, streetAddress, zoneID, unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice);
        this.owners.get(personID).setBuildings(curRegisterProperty.registerTheProperty(ownerID, buildings, buildingName, streetAddress, zoneID, unitNumber, floorNumber, squareMetersArea, totalRooms, totalBathrooms, baseRentPrice));
    }
//-------calls for Property Rental begin here------
    public void verifyTenantID(String tenantID, Map<String, Tenant> tenants){
        PropertyRental curPropertyRental = new PropertyRental(tenantID, tenants);
        curPropertyRental.verifyTenantID(tenantID, tenants);
    }
    public void verifyHouseID(String houseID, Map<String, House> houses){
        PropertyRental.verifyHouseID(houseID, houses);
    }
    public void verifyApartmentID(String unitNo, String buildingName, Map<String, Building> buildings){
        PropertyRental.verifyApartmentID(unitNo, buildingName, buildings);
    }
    public PropertyRental verifyInputFields(String propertyID, String tenantID, String ownerID, Date initialDate, PropertyType propertyType, Date contractStartDate, Date contractEndDate, Integer agreedMonthlyRent, Integer securityDepositAmount, PaymentFrequency paymentFrequency, double companyFeePercentage){
        PropertyRental curPropertyRental = new PropertyRental(this.houses, this.buildings, this.tenants, propertyID, tenantID, ownerID, initialDate, propertyType, contractStartDate, contractEndDate, agreedMonthlyRent, securityDepositAmount, paymentFrequency, companyFeePercentage);
        curPropertyRental.verifyInputFields(tenantID, initialDate, propertyType, contractStartDate, contractEndDate, agreedMonthlyRent, securityDepositAmount, paymentFrequency);
        return curPropertyRental;
    }
    public double calculateCompanyFee(PropertyRental curPropertyRental){
        return curPropertyRental.calculateCompanyFee();
    }
    public double calculateNetPayout(PropertyRental curPropertyRental){
        return curPropertyRental.calculateNetPayout();
    }
    public void updatePropertyStatus(PropertyRental curPropertyRental, Property property){
        curPropertyRental.updatePropertyStatus(property);
    }
    public void updateTenantOwnership(PropertyRental curPropertyRental, String tenantID, Property property, String propertyID){
        curPropertyRental.updateTenantOwnership(tenantID, property, propertyID);
    }
    public void createRentalAgreement(PropertyRental curPropertyRental){
        curPropertyRental.createRentalAgreement(this.rentalAgreements);
    }
//-------calls for Property Sale begin here------
    //verify available for apartment
    public void propertySale(String buildingName, String unitNo){
        PropertySale curPropertySale = new PropertySale(buildingName, unitNo, this.buildings);
        curPropertySale.verifyPropertyForSale(true);
        
    }
    //verify ownerID nad buyerPersonID
    public void propertySale(String buildingName, String unitNo, String ownerID, String buyerPersonID){
        PropertySale curPropertySale = new PropertySale(buildingName, unitNo, this.buildings);
        curPropertySale.verifyOwnerAndBuyerPersonIDs(this.owners, this.buildings, buildingName, unitNo, ownerID, buyerPersonID);
    }
    //creates PropertySale for current use case for apartments
    public PropertySale propertySale(String buildingName, String unitNo, String ownerID, String buyerPersonID, Date saleDate, Integer agreedSalePrice, double companyCommissionPercentage, Integer deedTransferNumber){
        PropertySale curPropertySale = new PropertySale(this.owners, this.buildings, buildingName, unitNo, ownerID, buyerPersonID, saleDate, agreedSalePrice, companyCommissionPercentage, deedTransferNumber);
        return curPropertySale;
    }
    //reassign apartment or house ownership
    public void propertySale(PropertySale curPropertySale, boolean isApartment){
        
        if(isApartment){
            curPropertySale.reassignApartmentOwnership();
        }else{
            curPropertySale.reassignHouseOwnership();
        }
    }
    
    //verify available for house
    public void propertySale(String houseID){
        PropertySale curPropertySale = new PropertySale(houseID, this.houses);
        curPropertySale.verifyPropertyForSale(false);
    }
    //verify property and ownerID for house
    public void propertySale(String houseID, String ownerID, String buyerPersonID){
        PropertySale curPropertySale = new PropertySale(houseID, this.houses);
        curPropertySale.verifyOwnerAndBuyerPersonIDs(this.owners, this.houses, ownerID, buyerPersonID);
    }
    //creates PropertySale for use case for house
    public PropertySale propertySale(String houseID, String ownerID, String buyerPersonID, Date saleDate, Integer agreedSalePrice, double companyCommissionPercentage, Integer deedTransferNumber){
        PropertySale curPropertySale = new PropertySale(this.owners, this.houses, houseID, ownerID, buyerPersonID, saleDate, agreedSalePrice, companyCommissionPercentage, deedTransferNumber);
        return curPropertySale;
    }
    //calculates commisisonTotal
    public double propertySale(PropertySale curPropertySale){
        return curPropertySale.calculateCommissionTotal();
    }








  



}
