package Model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public static class Tenant extends Client{
    //EmploymentStatus WAS created but it is not YET on UML diagram
    private EmploymentStatus employmentStatus;
    private double creditRatingScore;
    private String emergencyContact;
    private List<Tenancy> tenancies;

    //constructor
    public Tenant(String personId, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, EmploymentStatus status, double creditScore, String contact){
        super(personId, firstName, lastName, primaryAddress, phoneNumber, emailAddress);
        this.employmentStatus = status;
        this.creditRatingScore = creditScore;
        this.emergencyContact = contact;
        this.tenancies = new ArrayList<>();
    }
//getters
    public List<Tenancy> getTenancies(){
        return this.tenancies;
    }
    //How to implement this?
    public Tenancy getActiveTenancy(){
        for (Tenancy tenancy : this.tenancies){
            if(tenancy.isActive()){
                return tenancy;
            }
        }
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
        if (value == null || value.isEmpty()){
            throw new IllegalArgumentException("Employment status can not be empty");
        }
        try{
            this.employmentStatus = EmploymentStatus.valueOf(value.toUpperCase())
        }catch(IllegalArgumentException e){
            throw new IllegalArgumentException("Invalid emloyment status. Please check your spelling. Available options are:" + EmploymentStatus.values());
        }
    }
    //do we need to set a maximum? if yes - what is the seling?
    public void setCreditRatingScore(double score){
        if (score < 0 || score < 300 || score > 900){
            throw newIllegalArgumentException("Credit rating score cannot be a negative number");
        }
        this.creditRatingScore = score;
    }

    public void setEmergencyContact(String contact){
        this.emergencyContact = contact;
    }


}
