package Model;

public class ModifyDeleteProperty{
    private boolean isModifying;
    private boolean isDeleting;
    private String personId;

    public ModifyDeleteProperty(boolean isModifying, boolean isDeleting, String personId){
        this.isModifying = isModifying;
        this.isDeleting = isDeleting;
        this.personId = personId;
    }

    public boolean verifyProppertyIdExists(String personId){
        return this.personId.equals(personId);
    }
    public boolean validateUpdatedInputs(){
        
    }
    public boolean isRentedOrSold(){

    }
    public boolean modifyProperty(){

    }
    public boolean deleteProperty(){

    }
    public String getPropertyData(){

    }
    public void updateFields(){

    }
}   