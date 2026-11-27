package model;
import java.util.Map;

public class PropertyOwner extends Client{
    private String bankAccountNo;
    private String taxID;
    private String preferredPayoutMethod;
    private String commissionAgreementRate;
    private Map<String, Property> properties;

    public PropertyOwner(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, String commissionAgreementRate){
        super(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress);
        if(bankAccountNo == null || bankAccountNo.isBlank()){
            throw new IllegalArgumentException("Bank Account Number cannot be empty");
        }
        if (taxID == null || taxID.isEmpty()){
            throw new IllegalArgumentException("taxID cannot be empty");
        }
        if(preferredPayoutMethod == null || preferredPayoutMethod.isEmpty()){
            throw new IllegalArgumentException("Preferred Payout Method cannot be empty");
        }
        if(commissionAgreementRate == null || commissionAgreementRate.isEmpty()){
            throw new IllegalArgumentException("Commission Agreement Rate cannot be empty");
        }
        this.bankAccountNo = bankAccountNo;
        this.taxID = taxID;
        this.preferredPayoutMethod = preferredPayoutMethod;
        this.commissionAgreementRate = commissionAgreementRate;
    }

    //getters
    public String getBankAccountNo(){
        return this.bankAccountNo;
    }
    public String getTaxID(){
        return this.taxID;
    }
    public String getPreferredPayoutMethod(){
        return this.preferredPayoutMethod;
    }
    public String getCommissionAgreementRate(){
        return this.commissionAgreementRate;
    }
    public Map<String, Property> getProperties(){
        return this.properties;
    }

    //setters
    public void setBankAccountNo(String bankAccountNo){
        this.bankAccountNo = bankAccountNo;
    }
    public void setTaxID(String taxID){
        this.taxID = taxID;
    }
    public void setPreferredPayoutMethod(String preferredPayoutMethod){
        this.preferredPayoutMethod = preferredPayoutMethod;
    }
    public void setCommissionAgreementRate(String commissionAgreementRate){
        this.commissionAgreementRate = commissionAgreementRate;
    }
    public void setProperties(Map<String, Property> properties){
        this.properties = properties;
    }
}