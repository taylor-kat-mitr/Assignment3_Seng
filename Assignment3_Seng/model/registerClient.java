package model;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class registerClient{
    private String personID;
    private String firstName;
    private String lastName;
    private String primaryAddress;
    private String phoneNumber;
    private String emailAddress;
    private String bankAccountNo;
    private String taxID;
    private String preferredPayoutMethod;
    private double commissionAgreementRate;
    private EmploymentStatus employmentStatus;
    private int creditRatingScore;
    private String emergencyContact;
    private Map<String, PropertyOwner> owners;
    private Map<String, Tenant> tenants;

    public registerClient(Map<String, PropertyOwner> owners, String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, double commissionAgreementRate){
        this.personID = personID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.primaryAddress = primaryAddress;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
        this.bankAccountNo = bankAccountNo;
        this.taxID = taxID;
        this.preferredPayoutMethod = preferredPayoutMethod;
        this.commissionAgreementRate = commissionAgreementRate;
        this.owners = owners;
    }
    public registerClient(Map<String, Tenant> tenants, String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, EmploymentStatus status, int creditScore, String contact){
        this.personID = personID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.primaryAddress = primaryAddress;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
        this.employmentStatus = status;
        this.creditRatingScore = creditScore;
        this.emergencyContact = contact;
        this.tenants = tenants;
    }
    //this is register client for the tenant
    public Map<String, Tenant> registerTheClient(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, EmploymentStatus status, int creditScore, String contact){
        Tenant curClient = new Tenant(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, status, creditScore, contact);
        this.tenants.put(personID, curClient);
        return this.tenants;
    }

    //this is register client for the owner
    public Map<String, PropertyOwner> registerTheClient(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, double commissionAgreementRate){
        PropertyOwner curClient = new PropertyOwner(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
        this.owners.put(personID, curClient);
        return this.owners;
    }

    //verifys fields for owner registration
    public boolean verifyFields(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, double commissionAgreementRate){
        PropertyOwner curClient = new PropertyOwner(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
        return true;
    }
    //verify fields for tenant registration
    public boolean verifyFields(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, EmploymentStatus status, int creditScore, String contact){
        Tenant curClient = new Tenant(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, status, creditScore, contact);
        return true;
    }
    //verifys personID for client registration
    public void verifyPersonID(String personID, boolean isOwner, boolean isTenant){
        if(isOwner){
            if (this.owners.containsKey(personID)){
                throw new IllegalArgumentException("An Owner with that personID is already reigstered");
            }
        }else{
            if (this.tenants.containsKey(personID)){
                throw new IllegalArgumentException("A tenant with that personID is already reigstered");
            }
        }
        
    }
   
}

