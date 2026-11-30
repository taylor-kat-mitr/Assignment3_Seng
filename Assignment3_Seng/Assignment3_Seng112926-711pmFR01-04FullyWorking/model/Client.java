package model;
import java.util.Map;
import java.util.HashMap;
// CONSIDER 'name'
public class Client{
    protected String personId;
    protected String firstName;
    protected String lastName;
    protected String primaryAddress;
    protected String phoneNumber;
    protected String emailAddress;
    protected Map<String, Property> properties = new HashMap<>();

    public Client(String personID, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress){
        if(personID == null || personID.isEmpty()){
            throw new IllegalArgumentException("personID cannot be empty");
        }
        if(firstName == null || firstName.isEmpty()){
            throw new IllegalArgumentException("First name cannot be empty");
        }
        if(lastName == null || lastName.isEmpty()){
            throw new IllegalArgumentException("Last name cannot be empty");
        }
        if(primaryAddress == null || primaryAddress.isEmpty()){
            throw new IllegalArgumentException("Primary address cannot be empty");
        }
        if(phoneNumber == null || phoneNumber.isEmpty()){
            throw new IllegalArgumentException("Phone number cannot be empty");
        }
        if(emailAddress == null || emailAddress.isEmpty()){
            throw new IllegalArgumentException("Email address cannot be empty");
        }
        this.personId = personID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.primaryAddress = primaryAddress;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }

    public String getPersonId(){
        return personId;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public String getPrimaryAddress(){
        return primaryAddress;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public String getEmailAddress(){
        return emailAddress;
    }
    public Map<String, Property> getProperties(){
        return properties;
    }

    //setters
    public void setPersonId(String personId){
        this.personId = personId;
    }
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public void setPrimaryAddress(String primaryAddress){
        this.primaryAddress = primaryAddress;
    }
    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }
    public void setEmailAddress(String emailAddress){
        this.emailAddress = emailAddress;
    }
    public void setProperties(Map<String, Property> properties){
        this.properties = properties;
    }
}
