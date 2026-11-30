package model;

import java.util.Map;
import java.util.HashMap;

public class Tenant extends Client{
    private EmploymentStatus employmentStatus;
    private int creditRatingScore;
    private String emergencyContact;
    private Map<String, Property> properties = new HashMap<>();

    //constructor
    public Tenant(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress, EmploymentStatus employment, Integer creditRatingScore, String emergencyContact){
        super(personID, firstName, lastName, primaryAddress, phoneNumber, emailAddress); 
        if(employment == null){
            throw new IllegalArgumentException("Employment Status cannot be blank");
        }
        
        if(creditRatingScore == null){
            throw new IllegalArgumentException("Credit rating score cannot be empty");
        }
        if(emergencyContact == null || emergencyContact.isEmpty()){
            throw new IllegalArgumentException("Emergency contact cannot be empty");
        }
        this.employmentStatus = employment;
        this.creditRatingScore = creditRatingScore;
        this.emergencyContact = emergencyContact;
    }
    //getters
    public EmploymentStatus getEmploymentStatus(){
        return this.employmentStatus;
    }
    public Integer getCreditRatingScore(){
        return this.creditRatingScore;
    }
    public String getEmergencyContact(){
        return this.emergencyContact;
    }
    public Map<String, Property> getProperties(){
        return properties;
    }

    //setters
    public void setEmploymentStatus(EmploymentStatus status){
        this.employmentStatus = status;
    }
    public void setCreditRatingScore(Integer creditRatingScore){
        this.creditRatingScore = creditRatingScore;
    }
    public void setEmergencyContact(String emergencyContact){
        this.emergencyContact = emergencyContact;
    }
    public void setProperties(Map<String, Property> properties){
        this.properties = properties;
    }
    //public List<Tenancy> getTenancies(){
        //return new ArrayList<>();
    //}
    // //How to implement this?
    // public Tenancy getActiveTenancy(){
    //     return null;
    // }
}
