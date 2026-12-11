package model;

public class ItemModel extends LostAndFoundEntity {

  private String itemID;
  private String providedName;
  private String itemName;

  ItemModel(String itemID, String providedName, String itemName, boolean isFound, 
    ItemType itemType, String itemColor, String itemSize, String itemHeight, 
    String itemShape, String itemDescription, String foundDate, LocationModel location)  {

    super(isFound, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, foundDate, location);

    this.itemID = itemID;
    this.providedName = providedName;
    this.itemName = itemName;

  }

  ItemModel(String itemID, String providedName, boolean status, ItemType itemType, String itemColor, 
    String itemSize, String itemHeight, String itemShape, String itemDescription, LocationModel location)  {

    super(status, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, location);

    this.itemID = itemID;
    this.providedName = providedName;

  }

  public void  setProvidedName(String providedName){

    this.providedName = providedName;

  }

  public void setItemName(String itemName) {

    this.itemName = itemName;
  }

  
  public String getItemID(){

    return itemID;

  }

  public String getItemName(){

    return itemName;

  }


  public String getProvidedName(){

    return providedName;

  }
}
