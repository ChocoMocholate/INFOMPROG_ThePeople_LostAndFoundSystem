package model;

public class ItemModel extends LostAndFoundEntity {

  private String itemID;
  private String providedName;
  

  ItemModel(String itemID, String foundDate, String providedName, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription)  {

    super(itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, foundDate);

    this.itemID = itemID;
    this.providedName = providedName;

  }

  ItemModel(String foundDate, String providedName, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription)  {

    super(itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, foundDate);

    this.providedName = providedName;

  }



  public void  setProvidedName(String providedName){

    this.providedName = providedName;

  }


    this.foundLocation = location;

  }

  public String getItemID(){

    return itemID;

  }


  public String getProvidedName(){

    return providedName;

  }

  public LocationModel getFoundLocation(){

    return foundLocation;

  }
}
