package Model;

public class RealEstateCompany{
    //Compartment 2: Attributes
    private String companyName;
    private float standardFeePercentage;

    private List<PropertyOwner> owners = new ArrayList<>();
    private List<Tenant> tenants = new ArrayList<>();
    private List<Property> properties = new ArrayList<>();
    private List<Building> buildings = new ArrayList<>();
    private List<SaleTransaction> sales = new ArrayList<>();

//Consturctor
    public class RealEstateCompany(String name){
        this.companyName = name;
    }

    public RealEstateCompany(){
        owners = new ArrayList<>();
        tenants = new ArrayList<>();
        properties = new ArrayList<>();
        buildings = new ArrayList<>();
        sales = new ArrayList<>();
    }

//Getters
    public String getCompanyName(){
        return this.companyName;
    }


    //register owner
    public boolean registerOwner(PropertyOwner owner){
        if(owner == null || owners.comtains(owner)){return false;}
        owners.add(owner);
        return true;
    }
    //add owner (already included in registerOwner, however keft as a back up, if owner changes or addes (for example a spouse, a child. ec.))
    public void addOwner(PropertyOwner owner){
        this.owners.add(owner); //slides 19.6
        }
    //removes owner from the list of owners
    public void removeOwner(PropertyOwner owner){
        this.owners.remove(owner);
    }
    



    //register tenant
    public boolean registerTenant(Tenant tenant){
        if (tenant == null || tenants.contains(tenant)){return false;}
        tenants.add(tenant);
        return true;
    }
    //add tenant is already a part of register tenant, however left as a back up, so if tenant moves out from one appartment and moves in another in the system - they could be easily added
    public void addTenant(Tenant tenant){
        this.tenants.add(tenant);
    }
    //removes tenant from tenant list
    public void removeTenant (Tenant tenant){
        this.tenants.remove(tenant);
    }





    public boolean registerBuilding(Building building){
        if(building == null || buildings.contains(building)){return false;}
        buildings.add(building);
        return true;
    }

    public void addBuilding(Building building){
        this.buildings = building;
    }

    public void removeBuilding(Building building){
        this.buildings.remove(building);
    }




    //finds property by the giving ID;
    public void findProperty(String id){
        if(id == null){ return null;}
        for(Property property : properties){
            if (id.equals(property.propertyId)){return property;}
        }
        return null;
    }



    public void generateReport(){}





    public double calculateOwnerPayout(RentalAgreement agreement, TaxCalculator taxCalc){
        double rawFee = agreement.getMontlyRent();

        TaxReport report = taxCalc.generate(rawFee);
        return report.getNewPayout();
    }


    public List<SaleTransaction> getSales(){
        return new ArrayList<>(sales);
    }
//Setters
    public String setCompanyName(String name){
        this.companyName = name;
    }

    public void setSales(List<SaleTransaction> sale){
        this.sales = sales == null ? new ArrayList<>() : new ArrayList<>(sales);
    }


}
