package model;
import java.util.Map;
import java.util.HashMap;

public class PropertySale{
    private Map<String, PropertyOwner> owners;
    private Map<String, Building> buildings;
    private String buildingName;
    private String unitNo;
    private Map<String, House> houses;
    private String houseID;
    private String ownerID;
    private String buyerPersonID;
    private Date saleDate;
    private Integer agreedSalePrice;
    private double companyCommissionPercentage;
    private Integer deedTransferNumber;
    private Integer calculatedSalesCommission;

    //constructor for apartment ID verification
    public PropertySale(Map<String, Building> buildings, String buildingName, String unitNo, String ownerID, String buyerPersonID){
        this.buildingName = buildingName;
        this.unitNo = unitNo;
        this.ownerID = ownerID;
        this.buyerPersonID = buyerPersonID;
    }
    //constructor for house ID verification
    public PropertySale(Map<String, House> houses, String houseID, String ownerID, String buyerPersonID){
        this.houseID = houseID;
        this.ownerID = ownerID;
        this.buyerPersonID = buyerPersonID;
    }
    //full constructor for house
    public PropertySale(Map<String, PropertyOwner> owners, Map<String, House> houses, String houseID, String ownerID, String buyerPersonID, Date saleDate, Integer agreedSalePrice, double companyCommissionPercentage, Integer deedTransferNumber){
        if(houseID == null || houseID.isEmpty()){
            throw new IllegalArgumentException("House ID cannot be null");
        }
        if(ownerID == null || ownerID.isEmpty()){
            throw new IllegalArgumentException("Owner ID cannot be null");
        }
        if(buyerPersonID == null || buyerPersonID.isEmpty()){
            throw new IllegalArgumentException("Buyer person ID cannot be null");
        }
        if(saleDate == null){
            throw new IllegalArgumentException("Sale date cannot be null");
        }
        if(agreedSalePrice == null){
            throw new IllegalArgumentException("Agreed sale price cannot be null");
        }
        if(deedTransferNumber == null){
            throw new IllegalArgumentException("Deed transfer number cannot be empty");
        }
        this.owners = owners;
        this.houses = houses;
        this.houseID = houseID;
        this.ownerID = ownerID;
        this.buyerPersonID = buyerPersonID;
        this.saleDate = saleDate;
        this.agreedSalePrice = agreedSalePrice;
        this.companyCommissionPercentage = companyCommissionPercentage;
        this.deedTransferNumber = deedTransferNumber; 
    }
    //constructor for apartment
    public PropertySale(Map<String, PropertyOwner> owners, Map<String, Building> buildings, String buildingName, String unitNo, String ownerID, String buyerPersonID, Date saleDate, Integer agreedSalePrice, double companyCommissionPercentage, Integer deedTransferNumber){
        if(buildingName == null || buildingName.isEmpty()){
            throw new IllegalArgumentException("Building name cannot be null");
        }
        if(unitNo == null || unitNo.isEmpty()){
            throw new IllegalArgumentException("Unit number cannot be null");
        }
        if(ownerID == null || ownerID.isEmpty()){
            throw new IllegalArgumentException("Owner ID cannot be null");
        }
        if(buyerPersonID == null || buyerPersonID.isEmpty()){
            throw new IllegalArgumentException("Buyer person ID cannot be null");
        }
        if(saleDate == null){
            throw new IllegalArgumentException("Sale date cannot be null");
        }
        if(agreedSalePrice == null){
            throw new IllegalArgumentException("Agreed sale price cannot be null");
        }
        if(deedTransferNumber == null){
            throw new IllegalArgumentException("Deed transfer number cannot be empty");
        }
        this.owners = owners;
        this.buildings = buildings;
        this.buildingName = buildingName;
        this.unitNo = unitNo;
        this.ownerID = ownerID;
        this.buyerPersonID = buyerPersonID;
        this.saleDate = saleDate;
        this.agreedSalePrice = agreedSalePrice;
        this.companyCommissionPercentage = companyCommissionPercentage;
        this.deedTransferNumber = deedTransferNumber; 
    }

    public PropertySale(String buildingName, String unitNo, Map<String, Building> buildings){
        this.buildingName = buildingName;
        this.unitNo = unitNo;
        this.buildings = buildings;
    }
    public PropertySale(String houseID, Map<String, House> houses){
        this.houseID = houseID;
        this.houses = houses;
    }

    //verify apartment or house is for sale
    public void verifyPropertyForSale(boolean isApartment){
        if(isApartment){
            if(this.buildings == null || !this.buildings.containsKey(buildingName)|| this.buildings.get(buildingName).getApartments() == null || !this.buildings.get(this.buildingName).getApartments().containsKey(this. unitNo)){
                throw new IllegalArgumentException("The apartment information entered is not valid");
            }
            if(this.buildings.get(this.buildingName).getApartments().get(this.unitNo).getPropertyStatus() == PropertyStatus.AVAILABLE){
                return;
            }else{
                throw new IllegalArgumentException("The current apartment is not available");
            }
        }else{
            if(this.houses == null || !this.houses.containsKey(this.houseID)){
                throw new IllegalArgumentException("There are no currently registered houses");
            } 
            if(this.houses.get(this.houseID).getPropertyStatus() == PropertyStatus.AVAILABLE){
                return;
            }else{
                throw new IllegalArgumentException("The current house is not for sale");
            }
        }
    }
    //verify owner and buyerPerson ids for house
    public void verifyOwnerAndBuyerPersonIDs(Map<String, PropertyOwner> owners, Map<String, House> houses, String ownerID, String buyerPersonID){
        PropertyOwner curOwner = owners.get(houses.get(houseID).getOwnerID());
        if(!curOwner.getPersonId().equals(ownerID)){
            throw new IllegalArgumentException("Owner ID does not match houses owner");
        }
        owners.get(buyerPersonID);
    }

    //verify owner and buyerPerson ids for house
    public void verifyOwnerAndBuyerPersonIDs(Map<String, PropertyOwner> owners, Map<String, Building> buildings, String buildingName, String unitNo, String ownerID, String buyerPersonID){
        String curOwnerID = buildings.get(buildingName).getApartments().get(unitNo).getOwnerID();
        if(!curOwnerID.equals(ownerID)){
            throw new IllegalArgumentException("Owner ID does not match apartment owner");
        }
        owners.get(buyerPersonID);
    }

    //calculate commission total for houses and apartments
    public double calculateCommissionTotal(){
        return (this.agreedSalePrice) * companyCommissionPercentage;
    }

    //reassign property ownership for houses
    public void reassignHouseOwnership(){
        Map<String, House> curOwnerHouses = this.owners.get(ownerID).getHouses();
        House curHouse = curOwnerHouses.get(this.houseID);
        curHouse.setPropertyStatus(PropertyStatus.SOLD);
        curOwnerHouses.remove(curHouse.getHouseID());
        Map<String, House> curBuyerHouses = this.owners.get(buyerPersonID).getHouses();
        curBuyerHouses.put(this.houseID, curHouse);
        this.owners.get(buyerPersonID).setHouses(curBuyerHouses);
    }

    //reassign property ownership for apartments
    public void reassignApartmentOwnership(){
        Map<String, Apartment> curOwnerApartments = this.owners.get(this.ownerID).getBuildings().get(this.buildingName).getApartments();
        Apartment curApartment = curOwnerApartments.get(this.unitNo);
        curApartment.setPropertyStatus(PropertyStatus.SOLD);
        curOwnerApartments.remove(unitNo);
        if(this.owners.get(buyerPersonID).getBuildings() == null || !this.owners.get(buyerPersonID).getBuildings().containsKey(this.buildingName)){
            Map<String, Building> curBuyerBuildings = new HashMap<>();
            curBuyerBuildings.put(this.buildingName, this.owners.get(this.ownerID).getBuildings().get(this.buildingName));
            Map<String,Apartment> apartmentsToPut = new HashMap<>();
            apartmentsToPut.put(this.unitNo, curApartment);
            curBuyerBuildings.get(buildingName).setApartments(apartmentsToPut);
        }else{
            Map<String, Apartment> curBuyerApartments = this.owners.get(buyerPersonID).getBuildings().get(this.buildingName).getApartments();
            curBuyerApartments.put(this.unitNo, curApartment);
            this.owners.get(buyerPersonID).getBuildings().get(buildingName).setApartments(curBuyerApartments);
        }
        
    }





}
