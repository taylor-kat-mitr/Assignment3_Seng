package model;

public class Date{
    private Integer month;
    private Integer day;
    private Integer year;
    
    public Date(Integer month, Integer day, Integer year){
        if(month == null){
            throw new IllegalArgumentException("Month cannot be empty");
        }
        if(day == null){
            throw new IllegalArgumentException("Day cannot be empty");
        }
        if(year == null){
            throw new IllegalArgumentException("Year cannot be empty");
        }
        
        this.month = month;
        this.day = day;
        this.year = year;
    }

    //getters
    public Integer getMonth(){
        return this.month;
    }
    public Integer getDay(){
        return this.day;
    }
    public Integer getYear(){
        return this.year;
    }

    //setters
    public void setMonth(Integer month){
        this.month = month;
    }
    public void setDay(Integer day){
        this.day = day;
    }
    public void setYear(Integer year){
        this.year = year;
    }

}
