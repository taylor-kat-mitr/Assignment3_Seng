package Model;

public static class Tenant extends Client{
    private EmploymentStatus employmentStatus;
    private int creditRatingScore;
    private String emergencyContact;

    //constructor
    public Tenant(EmploymentStatus status, int creditScore, String contact){
        this.employmentStatus = status;
        this.creditRatingScore = creditScore;
        this.emergencyContact = contact;
    }
    //getters
    public List<Tenancy> getTenancies(){
        return new ArrayList<>();
    }
    //How to implement this?
    public Tenancy getActiveTenancy(){
        return null;
    }
}
