package model;

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;


public class RealEstateCompany{
    //Compartment 2: Attributes
    private String companyName;
    //private float standardFeePercentage;

    public Map<String, PropertyOwner> owners = new LinkedHashMap<>();
    public Map<String, Tenant> tenants = new LinkedHashMap<>();
    public List<Property> properties = new ArrayList<>();
    public List<Building> buildings = new ArrayList<>();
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
    public List<Property> getProperties(){
        return this.properties;
    }
    public List<Building> getBuildings(){
        return this.buildings;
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
    public void setProperties(List<Property> properties){
        this.properties = properties;
    }
    public void setBuildings(List<Building> buildings){
        this.buildings = buildings;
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
        currentRegisterClient.registerTheClient(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, status, creditScore, contact);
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
        currentRegisterClient.registerTheClient(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
    }

    
   


    //register owner
    // public boolean registerOwner(PropertyOwner owner){
    //     if(owner == null || owners.contains(owner)){return false;}
    //     owners.add(owner);
    //     return true;
    // }
    // //add owner (already included in registerOwner, however keft as a back up, if owner changes or addes (for example a spouse, a child. ec.))
    // public void addOwner(PropertyOwner owner){
    //     this.owners.add(owner); //slides 19.6
    //     }
    // //removes owner from the list of owners
    // public void removeOwner(PropertyOwner owner){
    //     this.owners.remove(owner);
    // }
    



    // //register tenant
    // public boolean registerTenant(Tenant tenant){
    //     if (tenant == null || tenants.contains(tenant)){return false;}
    //     tenants.add(tenant);
    //     return true;
    // }
    // //add tenant is already a part of register tenant, however left as a back up, so if tenant moves out from one appartment and moves in another in the system - they could be easily added
    // public void addTenant(Tenant tenant){
    //     this.tenants.add(tenant);
    // }
    // //removes tenant from tenant list
    // public void removeTenant (Tenant tenant){
    //     this.tenants.remove(tenant);
    // }





    public boolean registerBuilding(Building building){
        if(building == null || buildings.contains(building)){return false;}
        buildings.add(building);
        return true;
    }

    public void addBuilding(Building building){
        buildings.add(building);
    }

    public void removeBuilding(Building building){
        this.buildings.remove(building);
    }




    // //finds property by the giving ID;
    // public void findProperty(String id){
    //     if(id == null){ return null;}
    //     for(Property property : properties){
    //         if (id.equals(property.propertyId)){return property;}
    //     }
    //     return null;
    // }








    // public double calculateOwnerPayout(RentalAgreement agreement, TaxCalculator taxCalc){
    //     double rawFee = agreement.getMontlyRent();

    //     TaxReport report = taxCalc.generate(rawFee);
    //     return report.getNewPayout();
    // }


    // public List<SaleTransaction> getSales(){
    //     return new ArrayList<>(sales);
    // }



}
