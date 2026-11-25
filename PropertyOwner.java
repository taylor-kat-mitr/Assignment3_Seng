package Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PropertyOwner extends Client{
    private String taxId;
    private String bankAccountNo;
    private String preferredPaymentMethod;
    private double commissionAgreementRate;

//I was considering of making this final, but WHAT IF a new property will be added?
    private final List<Property> ownedProperties = new ArrayList<>();
    private final List<OwnershipRecord> ownershipRecords = new ArrayList<>();

    // CONSIDER 'name' 
    public PropertyOwner(String personId, String firstname, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String tax, String bankAccountNo, String preferredPaymentMethod, double commissionAgreementRate) {
        super(personId, firstName, lastName, primaryAddress, phoneNumber, emailAddress); //check if connects to the constuctor
        this.taxId = tax;
        this.bankAccountNo = bankAccountNo;
        this.preferredPaymentMethod = preferredPaymentMethod;
        this.commissionAgreementRate = commissionAgreementRate;
    }
//getters
    public String getTaxId(){
        return taxId;
    }
    public String getBankAccountNo(){
        return bankAccountNo;
    }
    public String getPreferredPaymentMethod(){
        return preferredPaymentMethod;
    }
    public String getCommissionAgreementRate(){
        return commissionAgreementRate;
    }
//check this later, can be errors in printing values;
    public List<Property> getOwnedProperties(){
        return Collections.unmodifiableList(ownedProperties);;
    }

    public List<OwnershipRecord> getOwnershipRecords(){
        return Collections.unmodifiableList(ownershipRecords);
    }
    pubcic List<Apartment> getOwnedApartments(){
        List<Apartment> apartments = new ArrayList<>();
        for (Property property : ownedProperties){
            if(property instanceof Apartment){
                apartments.add((Apartment)property);
            }
        }
        return apartments;
        }

    public void addOwnedProperty(Property property){
        if(property == null){
           throw new IllegalArgumentException("Property can not be null"); 
        }
        if(!ownedProperties.contains(property)){
            ownedProperties.add(property);
        }
    }
    public void removeOwnedProperty(Property property){
        if(property == null){
            throw new IllegalArgumentException("Property can not be deleted, if it does not exist");
        }
        ownedProperties.remove(property);
    }
    public void addOwnershipRecord(OwnershipRecord ownershipRecord){
        if(ownershipRecord == null){
            throw new IllegalArgumentException("Ownership record can not be null");
        }
        if(!ownershipRecords.contains(ownershipRecord)){
            ownershipRecords.add(ownershipRecord);
        }
    }
    public void removeOwnershipRecord(OwnershipRecord ownershipRecord){
        if(ownershipRecord == null){
            throw new IllegalArgumentException("Ownership record can not be removed if it does not exist");
        }
        ownershipRecords.remove(ownershipRecord);
    }
//setters
    public void setTaxId(String taxId){
        this.taxId = taxId;
    }

    public void setBankAccountNo(String bankAccountNo){
        this.bankAccountNo = bankAccountNo;
    }
    public void setPreferredPaymentMethod(String preferredPaymentMethod){
        this.preferredPaymentMethod = preferredPaymentMethod;
    }
    public void setCommissionAgreementRate(double commissionAgreementRate){
        //give an error if negative or bigger than 1 
            if(commissionAgreementRate < 0 || commissionAgreementRate > 1){
                throw new IllegalArgumentException("Commission agreement rate must be between 0 and 1");
            }

        this.commissionAgreementRate = commissionAgreementRate;
    }
    
    public void updateDetails(String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String preferredPaymentMethod){
        this.bacnkAccountNo = bankAccountNo;
        this.preferredPaymentMethod = preferredPaymentMethod;
    }

}