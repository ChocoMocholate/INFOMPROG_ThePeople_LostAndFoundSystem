package model;

import java.time.LocalDate;

public class LostAndFoundEntity implements DateGenerator{

  private ItemType itemType;
  private String itemColor;
  private String itemSize;
  private String itemHeight;
  private String itemShape;
  private String itemDescription;
  private String date;
  private LocationModel location;
  private boolean status;

  LostAndFoundEntity() {

  }
  
  LostAndFoundEntity (boolean status, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, String date, LocationModel location) {

    this.status = status;

    this.itemType = itemType;

    this.itemColor = itemColor;

    this.itemSize = itemSize;

    this.itemHeight = itemHeight;

    this.itemShape = itemShape;

    this.itemDescription = itemDescription;

    this.date = date;

    this.location = location;
  }

  public LostAndFoundEntity (boolean status, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, LocationModel location) {

    this.itemType = itemType;

    this.itemColor = itemColor;

    this.itemSize = itemSize;

    this.itemHeight = itemHeight;

    this.itemShape = itemShape;

    this.itemDescription = itemDescription;

    this.date = generateDate();

    this.status = status;

    this.location = location;
  }

  public String generateDate(){
    
    LocalDate dateToday= LocalDate.now(); 

    String stringDate = dateToday.toString();

    return stringDate;

  }

  public void setItemType(ItemType itemType) {

    this.itemType = itemType;

  }

  public void setItemColor(String itemColor) {

    this.itemColor = itemColor;
    
  }

  public void setItemSize(String itemSize) {

    this.itemSize = itemSize;

  }

  public void setItemHeight(String itemHeight) {

    this.itemHeight= itemHeight;

  }

  public void setItemShape(String itemShape) {

    this.itemShape = itemShape;
    
  }

  public void setLocation(LocationModel location) {

    this.location = location;
  }

  public void setStatus(boolean status){
    
    this.status = status;
  }

  public void setItemDescription(String itemDescription){

    this.itemDescription = itemDescription;
  }

  public ItemType getItemType(){
    
    return itemType;

  }

  public String getItemColor(){

    return itemColor;

  }

  public String getItemSize(){

    return itemSize;

  }

  public String getItemHeight(){

    return itemHeight;

  }

  public String getItemShape(){

    return itemShape;

  }

  public String getDate(){

    return date;

  }

  public LocationModel getLocation (){

    return location;
  }

  public boolean getStatus(){

    return status;
  }

  public String getItemDescription(){

    return itemDescription;
  }
}
