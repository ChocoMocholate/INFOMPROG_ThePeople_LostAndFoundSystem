package model;

public class ItemModel extends LostAndFoundEntity {

  private String itemID;
  // private Date foundDate;
  private String providedName;
  private LocationModel foundLocation;

  ItemModel(String itemID, String foundDate, String providedName, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription)  {

    super(itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, foundDate);

    this.itemID = itemID;
    //this.foundDate = foundDate;
    this.providedName = providedName;

  }

  public void setItemID(String itemID){

    this.itemID = itemID;

  }

  /*
  public void setFoundDate(String foundDate){

    this.foundDate = foundDate;
  } 
  */

  public void  setProvidedName(String providedName){

    this.providedName = providedName;

  }

  public void setFoundLocation(LocationModel location) {

    this.foundLocation = location;

  }

  public String getItemID(){

    return itemID;

  }

  /*
  public Date getFoundDate(){

    return foundDate;

  }
  */

  public String getProvidedName(){

    return providedName;

  }

  public LocationModel getFoundLocation(){

    return foundLocation;

  }
}
