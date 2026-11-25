package Model;
// CONSIDER 'name'
public static class Client{
    protected String personId;
    protected String firstName;
    protected String lastName;
    //NOT SURE IF NEEDED
    protected String name = firstName + " " + lastName;
    protected String primaryAddress;
    protected String phoneNumber;
    protected String emailAddress;

    public Client(String id, String firstName, String lastName, String primaryAddress, String phoneNumber, String emailAddress){
        this.personId = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.primaryAddress = primaryAddress;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }

    public Client(String id, String name){
        this.personId = id;
        this.name = name;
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

    public void validate(){
        return personId != null && firstName != null && lastName != null && primaryAddress != null && phoneNumber != null && emailAddress != null && emailAddress.comtains("@");
    }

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
}
