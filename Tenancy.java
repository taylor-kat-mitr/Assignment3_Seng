package Model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Tenancy{
    private String tenancyId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double agreedRent;
    private OccupancyStatus status;
    private List<Apartment> apartments;

    public Tenancy(String id, Date start, Date end, double agreedRent, OccupancyStatus status){
        this.tenancyId = id;
        this.startDate = start;
        this.endDate = end;
        this.agreedRent = agreedRent;
        this.status = status;
        this.apartments = new ArrayList<>();
    }
    //getters

    public List<Apartments> getApartments(){
        return apartments;
    }

    public addApartment(Apartment apartment){
        if(apartment != null){
            this.apartments.add(apartment);
        }
    }

    public removeApartment(Apartment apartment){
        return this.apartments.remove(apartment);
    }

    public void terminate(){
        this.status = OccupancyStatus.TERMINATED;
        this.endDate = LocalDate.now();
    }

    public boolean isActive(){
        return this.status == OccupancyStatus.ACTIVE(); 
    }

    public boolean validate(){
        return tenancyId != null && !tenancyId.isEmpty()
        && startDate != null && (endDate == null || !endDate.isBefore(startDate))
        && agreedRent >= 0;
    }




    public String getTenancyId(){
        return tenancyId;
    }
    public void setTenancyId(){
        this.tenancyId = tenancyId;
    }

    public LocalDate getStartDate(){
        return startDate;
    }
    public void setStartDate(LocalDate startDate){
        this.startDate =startDate;
    }

    public LocalDate getEndDate(){
        return endDate;
    }

    public void setEndDate(LocalDate endDate){
        if(endDate != null && startDate != null && endDate.isBefore(startDate)){
            throw new IllegalArgumentException("end date can not be earlier than the start date");
        }
        this.endDate =endDate;
    }

    public double getAgreedRent(){
        return agreedRent;
    }
    public void setAgreedRent(double agreedRent){
        if(agreedRent == null || agreedRent < 0){
            throw new IllegalArgumentException("agreedRent can not be null or a negative number");
        }
        this.agreedRent = agreedRent;
    }
    public OccupancyStatus getStatus(){
        return OccupancyStatus status;
    }
    public void OccupancyStatus setStatus(OccupancyStatus status){
        this.status = status;
    }
}
