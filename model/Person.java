package Model;

public abstract class Person{
    protected String personID;
    protected String name;
    public Person(String id, String name){
        this.personID = id;
        this.name = name;
    }
}