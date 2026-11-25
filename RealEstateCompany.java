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
//if i understood correctly, instanceof is used to check if an object is an instance of a class or subclass
    public boolean registerClient(CLient client){
        System.out.println("Are you are propertyOwner or a Tenant?");
        if(client == null){
            return "Invalid input. Please try again. Client can not be null";
        }
        if(client instanceof PropertyOwner){
            return registerOwner((PropertyOwner) client);
        }else if (client instanceof Tenant){}
        }
    }

        //i was thinking of checking the persons ID but I am not sure if I am thinking in the right direction.

        if(client instanceof PropertyOwner){
            owners.add((PropertyOwner) client);
        }else if(client instanceof Tenant){
            tenants.add((Tenant) client);
        }else{
            System.out.println("Invalid input. Please try again");
            return false;}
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


    public boolean registerProperty(Property property){
        if(property == null || properties.contains(property)){return false;}
        properties.add(property);
        System.out.println("Property registered successfully");
        return true;
    }

<<<<<<< HEAD
    public boolean registerApartment(Apartment apartment){
        if(apartment == null || apartments.contains(apartment)){return false;}
        apartments.add(apartment);
        return true;
    }
=======
    public void removeProperty(Property property){
        this.properties.remove(property);
     }
>>>>>>> 4e3e90571ebf19a8616cf58b15bd953280925261

    public void addApartment(Building building){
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
