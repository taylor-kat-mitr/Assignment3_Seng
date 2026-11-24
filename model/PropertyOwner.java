package model;

public class PropertyOwner extends Client{
    private String bankAccountNo;
    private String taxID;
    private String preferredPayoutMethod;
    private String commissionAgreementRate;

    public PropertyOwner(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, String commissionAgreementRate){
        super(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress); //check if connects to the constuctor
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
}