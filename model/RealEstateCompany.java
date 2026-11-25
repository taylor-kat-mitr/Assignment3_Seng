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

//Consturctor
    public RealEstateCompany(String name){
        this.companyName = name;
    }

//Getters
    public String getCompanyName(){
        return this.companyName;
    }
    
    //verifys fields for owner registration
    public boolean verifyFields(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, String commissionAgreementRate){
        PropertyOwner curClient = new PropertyOwner(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
        return true;
    }
    //verify fields for tenant registration
    public boolean verifyFields(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, EmploymentStatus status, int creditScore, String contact){
        Tenant curClient = new Tenant(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, status, creditScore, contact);
        return true;
    }
    //verifys personID for client registration
    public void verifyPersonID(String personID){
        if (owners.containsKey(personID)){
            throw new IllegalArgumentException("An Owner with that personID is already reigstered");
        }
    }

    //this is register client for the tenant
    public void registerClient(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, EmploymentStatus status, int creditScore, String contact){
        Tenant curClient = new Tenant(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, status, creditScore, contact);
        tenants.put(personID, curClient);
    }

    //this is register client for the owner
    public void registerClient(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, String bankAccountNo, String taxID, String preferredPayoutMethod, String commissionAgreementRate){
        PropertyOwner curClient = new PropertyOwner(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress, bankAccountNo, taxID, preferredPayoutMethod, commissionAgreementRate);
        owners.put(personID, curClient);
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
//Setters
    public void setCompanyName(String name){
        this.companyName = name;
    }



}
