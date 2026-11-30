// package model;

// public class SaleTransaction{
//     private String saleID;
//     private String propertyID;
//     private String ownerID;
//     private String buyerID;

//     private Date saleDate;
//     private Property propertyType;

//     private String streetAddress;
//     private String zoneID;

//     private int rooms;
//     private int area;
//     private int baseRentPrice;

//     private double salePrice;
//     private double commission;
//     private int deedTransferNumber;

//     public SaleTransaction(String saleID, String propertyID, String ownerID, 
//     String buyerID, Date saleDate, Property propertyType, String streetAddress, 
//     String zoneID, int rooms, int area, int baseRentPrice, double salePrice, 
//     double commission, int deedTransferNumber){
//         setSaleID(saleID);
//         setPropertyID(propertyID);
//         setOwnerID(ownerID);
//         setBuyerID(buyerID);
//         setSaleDate(saleDate);
//         setPropertyType(propertyType);
//         setStreetAddress(streetAddress);
//         setZoneID(zoneID);
//         setRooms(rooms);
//         setArea(area);
//         setBaseRentPrice(baseRentPrice);
//         setSalePrice(salePrice);
//         setCommission(commission);
//         setDeedTransferNumber(deedTransferNumber);
//     }

//     public SaleTransaction(String saleID, String propertyID, String ownerID, 
//     String buyerID, Date saleDate, Property propertyType, int baseRentPrice, double salePrice, 
//     double commission, int deedTransferNumber){
//         setSaleID(saleID);
//         setPropertyID(propertyID);
//         setOwnerID(ownerID);
//         setBuyerID(buyerID);
//         setSaleDate(saleDate);
//         setPropertyType(propertyType);
//         setBaseRentPrice(baseRentPrice);
//         setSalePrice(salePrice);
//         setCommission(commission);
//         setDeedTransferNumber(deedTransferNumber);
//     }

//     public String getSaleID(){return saleID;}
//     public void setSaleID(String saleID){
//         if(saleID == null || saleID.isBlank()){
//             throw new IllegalArgumentException("Sale ID can not be empty");
//         }
//         this.saleID = saleID;
//     }

//     public String getPropertyID(){return propertyID;}
//     public void setPropertyID(String propertyID){
//         if(propertyID == null || propertyID.isBlank()){
//             throw new IllegalArgumentException("Property ID can not be empty");
//         }
//         this.propertyID = propertyID;
//     }

//     public String getOwnerID(){return ownerID;}
//     public void setOwnerID(String ownerID){
//         if(ownerID == null || ownerID.isBlank()){
//             throw new IllegalArgumentException("Owner ID can not be empty");
//         }
//         this.ownerID = ownerID;
//     }

//     public String getBuyerID(){return buyerID;}
//     public void setBuyerID(String buyerID){
//         if(buyerID == null || buyerID.isBlank()){
//             throw new IllegalArgumentException("Buyer ID can not be empty");
//         }
//         this.buyerID = buyerID;
//     }

//     public Date getSaleDate(){return saleDate;}
//     public void setSaleDate(Date saleDate){
//         if(saleDate == null || saleDate.isBlank()){
//             throw new IllegalArgumentException("Sale Date can not be empty");
//         }
//         this.saleDate = saleDate;
//     }

//     public Property getPropertyType(){return propertyType;}
//     public void setPropertyType(Property propertyType){
//         if(propertyType == null || propertyType.isBlank()){
//             throw new IllegalArgumentException("Property Type can not be empty");
//         }
//         this.propertyType = propertyType;
//     }

//     public String getStreetAddress(){return streetAddress;}
//     public void setStreetAddress(String streetAddress){
//         if(streetAddress == null || streetAddress.isBlank()){
//             throw new IllegalArgumentException("Street Address can not be empty");
//         }
//         this.streetAddress = streetAddress;
//     }

//     public String getZoneID(){return zoneID;}
//     public void setZoneID(String zoneID){
//         if(zoneID == null || zoneID.isBlank()){
//             throw new IllegalArgumentException("Zone ID can not be empty");
//         }
//         this.zoneID = zoneID;
//     }

//     public int getRooms(){return rooms;}
//     public void setRooms(int rooms){
//         if(rooms == null || rooms.isBlank()){
//             throw new IllegalArgumentException("Rooms can not be empty");
//         }
//         this.rooms = rooms;
//     }

//     public int getArea(){return area;}
//     public void setArea(int area){
//         if(area == null || area.isBlank()){
//             throw new IllegalArgumentException("Area can not be empty");
//         }
//         this.area = area;
//     }

//     public int getBaseRentPrice(){return baseRentPrice;}
//     public void setBaseRentPrice(int baseRentPrice){
//          if(baseRentPrice == null || baseRentPrice.isBlank()){
//             throw new IllegalArgumentException("Base Rent Price can not be empty");
//         }
//         this.baseRentPrice = baseRentPrice;
//     }

//     public double getSalePrice(){return salePrice;}
//     public void setSalePrice(){
//         if(salePrice == null || salePrice <= 0 || salePrice.isBlank()){
//             throw new IllegalArgumentException("Sale Price can not be empty or less or equal to 0");
//         }
//     }

//     public double getCommission(){return commission;}
//     public void setCommission(){
//         if(commission == null || commission <= 0 || commission.isBlank()){
//             throw new IllegalArgumentException("Commission can not be empty or less or equal to 0");
//         }
//     }

//     public int getDeedTransferNumber(){return deedTransferNumber;}
//     public void setDeedTransferNumber(int deedTransferNumber){
//         if(deedTransferNumber == null || deedTransferNumber <= 0 || deedTransferNumber.isBlank()){
//             throw new IllegalArgumentException("deedTransferNumber can not be empty or less or equal to 0");
//         }
//     }

// }

//when complete a sale in FR-04 save with
//company.sales.put(saleID, new SaleTransaction(saleID, propertyID, ownerID, buyerID, saleDate, salePrice, commission, deedTransferNumber));





// //if(saleID == null || saleID.isBlank()){
//             throw new IllegalArgumentException("Sale ID can not be empty");
//         }
//         if(propertyID == null || propertyID.isBlank()){
//             throw new IllegalArgumentException("Property ID can not be empty");
//         }
//         if(ownerID == null || ownerID.isBlank()){
//             throw new IllegalArgumentException("Owner ID can not be empty");
//         }
//         if(buyerID == null || buyerID.isBlank()){
//             throw new IllegalArgumentException("Buyer ID can not be empty");
//         }
//         if(saleDate == null || saleDate.isBlank()){
//             throw new IllegalArgumentException("Sale Date can not be empty");
//         }
//         if(salePrice == null || salePrice <= 0 || salePrice.isBlank()){
//             throw new IllegalArgumentException("Sale Price can not be empty or less or equal to 0");
//         }
//         if(commission == null || commission <= 0 || commission.isBlank()){
//             throw new IllegalArgumentException("Commission can not be empty or less or equal to 0");
//         }
//         if(deedTransferNumber == null || deedTransferNumber <= 0 || deedTransferNumber.isBlank()){
//             throw new IllegalArgumentException("deedTransferNumber can not be empty or less or equal to 0");
//         }

//         this.saleID =saleID;
//         this.propertyID =propertyID;
//         this.ownerID =ownerID;
//         this.buyerID = buyerID;

//         this.saleDate = saleDate;
//         this.propertyType = propertyType;

//         this.streetAddress = streetAddress;
//         this.zoneID = zoneID;
//         this.salePrice = salePrice;
//         this.commission = commission;
//         this.deedTransferNumber = deedTransferNumber;