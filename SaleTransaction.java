package Model;

import java.time.LocalDate;

public class SaleTransaction{
    private String transactionId;
    private LocalDate saleDate;
    private double agreementSalePrice;
    private double companyCommissionPercentage;
    private String deedTransferNumber;

    public SaleTransaction(){
        this.saleDate = LocalDate.now();//looked up in library 
    }

    public SaleTransaction(String transactionId, LocalDate saleDate, double agreementSalePrice, double companyCommissionPercentage, String deedTransferNumber){
        this.transactionId = transactionId;
        this.saleDate = saleDate; 
        this.agreementSalePrice = agreementSalePrice;
        this.companyCommissionPercentage = companyCommissionPercentage;
        this.deedTransferNumber = deedTransferNumber;
    }

    public double calculateCommission(){
        //the assumption is that the percentage is whole 
        double answer = agreementSalePrice * (companyCommissionPercentage / 100.0);
        return answer;
    }
    public double calculateSellerProceeds(){
        double answer = agreementSalePrice - calculateCommission();
        return answer;
    }
    public String createSummaryOfCosts(){
        return "Transaction ID: " + transactionId + "\n" 
        + "Sale Date: " + saleDate + "\n" 
        + "Deed Transfer Number: " + deedTransferNumber + "\n" 
        + "Sale Price: " + agreementSalePrice + "\n" 
        + "Commission: " + calculateCommission() + "\n"
        + "Seller Proceeds: " + calculateSellerProceeds();
    } 
//getters and setters for the private variables
    
    public LocalDate getSaleDate(){
        return saleDate;
    }
    public void setSaleDate(LocalDate saleDate){
        this.saleDate = saleDate;
    }

    public String getTransactionId(){
        return transactionId;
    }
    public void setTransactionId(String transactionId){
        this.transactionId = transactionId;
    }

    public double getAgreementSalePrice(){
        return agreementSalePrice;
    }
    public void setAgreementSalePrice(double agreementSalePrice){
        if(agreementSalePrice == null || agreementSalePrice < 0){
            throw new IllegalArgumentException("agreementSalePrice can not be null or negative");
        }
        this.agreementSalePrice = agreementSalePrice;
    }
    public double getCompanyCommissionPercentage(){
        return companyCommissionPercentage;
    }
    public void setCompanyCommissionPercentage(double companyCommissionPercentage){
        if(companyCommissionPercentage == null || companyCommissionPercentage < 0){
            throw new IllegalArgumentException("companyCommissionPercentage can not be null or negative");
        }
        this.companyCommissionPercentage = companyCommissionPercentage;
    }

    public String getDeedTransferNumber(){
        return deedTransferNumber;
    }
    public void setDeedTransferNumber(String deedTransferNumber){
        return deedTransferNumber;
    }
}