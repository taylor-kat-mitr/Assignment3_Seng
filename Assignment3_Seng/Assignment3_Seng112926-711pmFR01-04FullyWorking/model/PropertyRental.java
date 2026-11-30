package model;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

//check agreementID and check for the pre-existed agreement between property and tenant

public class PropertyRental{
    private Map<String, House> houses;
    private Map<String, Building> buildings;
    private Map<String, Tenant> tenants;
    private String propertyID;
    private String tenantID;
    private String ownerID;
    private Date initialDate;
    private PropertyType propertyType;
    private Date contractStartDate;
    private Date contractEndDate;
    private Integer agreedMonthlyRent;
    private Integer securityDepositAmount;
    private PaymentFrequency paymentFrequency;
    private double companyFeePercentage;
    private Map<String, RentalAgreement> rentalAgreements;

    public PropertyRental(Map<String, House> houses, Map<String, Building> buildings, Map<String, Tenant> tenants, String propertyID, String tenantID, String ownerID, Date initialDate, PropertyType propertyType, Date contractStartDate, Date contractEndDate, Integer agreedMonthlyRent, Integer securityDepositAmount, PaymentFrequency paymentFrequency, double companyFeePercentage){
        this.houses = houses;
        this.buildings = buildings;
        this.tenants = tenants;
        this.propertyID = propertyID;
        this.tenantID = tenantID;
        this.ownerID = ownerID;
        this.initialDate = initialDate;
        this.propertyType = propertyType;
        this.contractStartDate = contractStartDate;
        this.contractEndDate = contractEndDate;
        this.agreedMonthlyRent = agreedMonthlyRent;
        this.securityDepositAmount = securityDepositAmount;
        this.paymentFrequency = paymentFrequency;
        this.companyFeePercentage = companyFeePercentage;
    }
    public PropertyRental(String tenantID, Map<String, Tenant> tenants){
        this.tenantID = tenantID;
        this.tenants = tenants;
    }

    public void verifyTenantID(String tenantID, Map<String, Tenant> tenants){
        if(tenants.containsKey(tenantID)){
            return;
        }else{
            throw new IllegalArgumentException("There is no tenant with this TenantID in the date base");
        }
    }
    
    public static void verifyHouseID(String houseID, Map<String, House> houses){
        if(houses.containsKey(houseID)){
            return;
        }else{
            throw new IllegalArgumentException("There is no house with this house ID");
        }
    }

    public static void verifyApartmentID(String unitNo, String buildingName, Map<String, Building> buildings){
        if(buildings.containsKey(buildingName)){
            if(buildings.get(buildingName).getApartments().containsKey(unitNo)){
                return;
            }else{
                throw new IllegalArgumentException("There is no apartment with this unit no");
            }
        }else{
            throw new IllegalArgumentException("There is no building with this building ID");
        }
    }

    public void verifyInputFields(String tenantID, Date initialDate, PropertyType propertyType, Date contractStartDate, Date contractEndDate, Integer agreedMonthlyRent, Integer securityDepositAmount, PaymentFrequency paymentFrequency){
        RentalAgreement tempAgreement = new RentalAgreement(tenantID, initialDate, propertyType, contractStartDate, contractEndDate, agreedMonthlyRent, securityDepositAmount, paymentFrequency);
    }

    public double calculateCompanyFee(){
        return agreedMonthlyRent*companyFeePercentage;
    }

    public double calculateNetPayout(){
        return agreedMonthlyRent - calculateCompanyFee();
    }
    public void updatePropertyStatus(Property property){
        property.setPropertyStatus(PropertyStatus.RENTED);
    }
    
    public void updateTenantOwnership(String tenantID, Property property, String propertyID){
        Tenant curTenant = tenants.get(tenantID);
        Map<String, Property> tenantProperties = curTenant.getProperties();
        tenantProperties.put(propertyID, property);
    }

    public void createRentalAgreement(Map<String, RentalAgreement> rentalAgreements){
        if(propertyID == null){
            throw new IllegalStateException("Property must be assigned a value before creating the agreement");
        }
        if(ownerID == null){
            throw new IllegalStateException("Owner must be assigned a value before creating the agreement");
        }

        String agreementID = propertyID + "-" + tenantID;
        if(rentalAgreements.containsKey(agreementID)){
            throw new IllegalArgumentException("A rental agreement already exists for theis tenant and property");
        }
        
        RentalAgreement agreement = new RentalAgreement(propertyID, tenantID, ownerID, initialDate, propertyType, contractStartDate, contractEndDate, agreedMonthlyRent, securityDepositAmount, paymentFrequency);
        rentalAgreements.put(tenantID, agreement);
    }

    public void setRentalProperty(String propertyID, String ownerID){
        if(propertyID == null || propertyID.isBlank()){
            throw new IllegalArgumentException("Property ID can not be empty");
        }
        if(ownerID == null || ownerID.isBlank()){
            throw new IllegalArgumentException("Owner ID can not be empty");
        }

        this.propertyID = propertyID;
        this.ownerID = ownerID;
    }

}
