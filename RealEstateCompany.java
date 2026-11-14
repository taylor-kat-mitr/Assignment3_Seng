package Model;

public class RealEstateCompany{
    //Compartment 2: Attributes
    private String companyName;
    private float standardFeePercentage;

    public List<PropertyOwner> owners = new ArrayList<>();
    public List<Tenant> tenants = new ArrayList<>();
    public List<Property> properties = new ArrayList<>();
    public List<Building> buildings = new ArrayList<>();
    public List<SaleTransaction> sales = new ArrayList<>();

//Consturctor
    public class RealEstateCompany(String name){
        this.companyName = name;
    }

//Getters
    public String getCompanyName(){
        return this.companyName;
    }
    //register owner
    public boolean registerOwner(PropertyOwner owner){
        if(owner == null || owners.comtains(owner)){return false;}
        owners.add(owner);
        return false;
    }
    //add owner (already included in registerOwner, however keft as a back up)
    public void addOwner(PropertyOwner owner){
        this.owners.add(owner); //slides 19.6
        }
    
    //register tenant
    public boolean regi

    public void addTenant(Tenant tenant){
        this.tenant.add(tenant);
    }

    public void findProperty(String id){
        return this.
    }
    public --- generateReport(){

    }

    public double calculateOwnerPayout(RentalAgreement agreement, TaxCalculator taxCalc){
        double rawFee = agreement.getMontlyRent();

        TaxReport report = taxCalc.generate(rawFee);
        return report.getNewPayout();
    }
//Setters
    public String setCompanyName(String name){
        this.companyName = name;
    }


}