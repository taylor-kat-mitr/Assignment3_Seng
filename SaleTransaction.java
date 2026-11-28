package model;

public class SaleTransaction{
    private String saleID;
    private String propertyID;
    private String ownerID;
    private String buyerID;

    private Date saleDate;
    private double salePrice;
    private double commission;
    private int deedTransferNumber;

    public SaleTransaction(String saleID, String propertyID, String ownerID, String buyerID, Date saleDate, double salePrice, double commission, int deedTransferNumber){
        if(saleID == null || saleID.isBlank()){
            throw new IllegalArgumentException("Sale ID can not be empty");
        }
        if(propertyID == null || propertyID.isBlank()){
            throw new IllegalArgumentException("Property ID can not be empty");
        }
        if(ownerID == null || ownerID.isBlank()){
            throw new IllegalArgumentException("Owner ID can not be empty");
        }
        if(buyerID == null || buyerID.isBlank()){
            throw new IllegalArgumentException("Buyer ID can not be empty");
        }
        if(saleDate == null || saleDate.isBlank()){
            throw new IllegalArgumentException("Sale Date can not be empty");
        }
        if(salePrice == null || salePrice <= 0 || salePrice.isBlank()){
            throw new IllegalArgumentException("Sale Price can not be empty or less or equal to 0");
        }
        if(commission == null || commission <= 0 || commission.isBlank()){
            throw new IllegalArgumentException("Commission can not be empty or less or equal to 0");
        }
        if(deedTransferNumber == null || deedTransferNumber <= 0 || deedTransferNumber.isBlank()){
            throw new IllegalArgumentException("deedTransferNumber can not be empty or less or equal to 0");
        }

        this.saleID =saleID;
        this.propertyID =propertyID;
        this.ownerID =ownerID;
        this.buyerID = buyerID;
        this.saleDate = saleDate;
        this.salePrice = salePrice;
        this.commission = commission;
        this.deedTransferNumber = deedTransferNumber;
    }

    public String getSaleID(){return saleID;}
    public void setSaleID(String saleID){
        if(saleID == null || saleID.isBlank()){
            throw new IllegalArgumentException("Sale ID can not be empty");
        }
        this.saleID = saleID;
    }

    public String getPropertyID(){return propertyID;}
    public void setPropertyID(String propertyID){}

    public String getOwnerID(){return ownerID;}
    public void setOwnerID(){}

    public String getBuyerID(){return buyerID;}
    public void setBuyerID(){}

    public Date getSaleDate(){}
    public void setSaleDate(){}

    public double getSalePrice(){}
    public void setSalePrice(){}

    public double getCommission(){}
    public void setCommission(){}

    public int getDeedTransferNumber(){}
    public void setDeedTransferNumber(int deedTransferNumber){

    }

}

//when complete a sale in FR-04 save with
//company.sales.put(saleID, new SaleTransaction(saleID, propertyID, ownerID, buyerID, saleDate, salePrice, commission, deedTransferNumber));