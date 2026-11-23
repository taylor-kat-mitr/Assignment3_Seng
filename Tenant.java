package Model;

public static class Tenant extends Client{
    //EmploymentStatus WAS created but it is not YET on UML diagram
    private EmploymentStatus employmentStatus;
    private double creditRatingScore;
    private String emergencyContact;

    //constructor
    public Tenant(String personId, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, EmploymentStatus status, double creditScore, String contact){
        super(personId, firstName, lastName, primaryAddress, phoneNumber, emailAddress);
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

    public String getEmploymentStatus(){
        return emplaymentStatus;
    }
    public double getCreditRatingScore(){
        return creditRatingScore;
    }
    public String getEmergencyContact(){
        return emergencyContact;
    }
//setters
    //because we working with enum, we need to convert the users input and check for the match. if there is no match -> exception
    // https://docs.oracle.com/javase/tutorial/reflect/special/enumSetGet.html
    public String setEmploymentStatus(String value){
        try{
            this.value = EmploymentStatus.valueOf(value.toUpperCase())
        }catch(IllegalArgumentException){
            throw new IllegalArgumentException("Invalid emloyment status. Please check your spelling. Available options are:" + EmploymentStatus.values());
        }
    }
    //do we need to set a maximum? if yes - what is the seling?
    public void setCreditRatingScore(double score){
        if (score < 0){
            throw newIllegalArgumentException("Credit rating score cannot be a negative number");
        }
        this.creditRatingScore = score;
    }

    public void setEmergencyContact(String contact){
        this.emergencyContact = contact;
    }


}
