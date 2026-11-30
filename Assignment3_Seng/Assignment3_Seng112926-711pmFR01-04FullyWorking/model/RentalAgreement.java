package model;

public class RentalAgreement{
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
    
    public RentalAgreement(String tenantID, Date initialDate, PropertyType propertyType, Date contractStartDate, Date contractEndDate, Integer agreedMonthlyRent, Integer securityDepositAmount, PaymentFrequency paymentFrequency){
        if(tenantID == null || tenantID.isBlank()){
            throw new IllegalArgumentException("Tenant ID cannot be blank");
        }
        if(initialDate == null){
            throw new IllegalArgumentException("Initial date cannot be empty");
        }
        if(propertyType == null){
            throw new IllegalArgumentException("Property type cannot be empty");
        }
        if(contractStartDate == null){
            throw new IllegalArgumentException("Contract start date cannot be empty");
        }
        if(contractEndDate == null){
            throw new IllegalArgumentException("Contract end date cannot be empty");
        }
        if(agreedMonthlyRent == null){
            throw new IllegalArgumentException("Agreed monthly rent cannot be empty");
        }
        if(securityDepositAmount == null){
            throw new IllegalArgumentException("Security deposit amount cannot be empty");
        }
        if(paymentFrequency == null){
            throw new IllegalArgumentException("Payment frequency cannot be empty");
        }
        this.tenantID = tenantID;
        this.initialDate = initialDate;
        this.propertyType = propertyType;
        this.contractStartDate = contractStartDate;
        this.contractEndDate = contractEndDate;
        this.agreedMonthlyRent = agreedMonthlyRent;
        this.securityDepositAmount = securityDepositAmount;
        this.paymentFrequency = paymentFrequency;
    }
    public RentalAgreement(String propertyID, String tenantID, String ownerID, Date initialDate, PropertyType propertyType, Date contractStartDate, Date contractEndDate, Integer agreedMonthlyRent, Integer securityDepositAmount, PaymentFrequency paymentFrequency){
        this.propertyID = propertyID;
        this.ownerID = ownerID;
        this.tenantID = tenantID;
        this.initialDate = initialDate;
        this.propertyType = propertyType;
        this.contractStartDate = contractStartDate;
        this.contractEndDate = contractEndDate;
        this.agreedMonthlyRent = agreedMonthlyRent;
        this.securityDepositAmount = securityDepositAmount;
        this.paymentFrequency = paymentFrequency;
    }

    //getters
    public String getTenantID(){
        return tenantID;
    }
    public String getOwnerID(){
        return ownerID;
    }
    public Date getInitialDate(){
        return initialDate;
    }
    public PropertyType getPropertyType(){
        return propertyType;
    }
    public Date getContractStartDate(){
        return contractStartDate;
    }
    public Date getContractEndDate(){
        return contractEndDate;
    }
    public Integer getAgreedMonthlyRent(){
        return agreedMonthlyRent;
    }
    public Integer getSecurityDepositAmount(){
        return securityDepositAmount;
    }
    public PaymentFrequency getPaymentFrequency(){
        return paymentFrequency;
    }

    public String getPropertyID(){
        return propertyID;
    }
    
    //setters
    public void setPropertyID(String propertyID){
        this.propertyID = propertyID;
    }

    public void setTenantID(String tenantID){
        this.tenantID = tenantID;
    }
    public void setOwnerID(String ownerID){
        this.ownerID = ownerID;
    }
    public void setInitialDate(Date initialDate){
        this.initialDate = initialDate;
    }
    public void setPropertyType(PropertyType propertyType){
        this.propertyType = propertyType;
    }
    public void setContractStartDate(Date contractStartDate){
        this.contractStartDate = contractStartDate;
    }
    public void setContractEndDate(Date contractEndDate){
        this.contractEndDate = contractEndDate;
    }
    public void setAgreedMonthlyRent(Integer agreedMonthlyRent){
        this.agreedMonthlyRent = agreedMonthlyRent;
    }
    public void setSecurityDepositAmount(Integer securityDepositAmount){
        this.securityDepositAmount = securityDepositAmount;
    }
    public void setPaymentFrequency(PaymentFrequency paymentFrequency){
        this.paymentFrequency = paymentFrequency;
    }
}
