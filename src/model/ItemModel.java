public class ItemModel extends LostAndFoundEntity {

  private String itemID;
  private Date foundDate;
  private String providedName;
  private LocationModel foundLocation;

  ItemModel(String itemID, Date foundDate, String providedName, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, String date)  {

    super(itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription date);

    this.itemID = itemID;
    this.foundDate = foundDate;
    this.providedName = providedName;

  }

  public void setItemID(String itemID){

    this.itemID = itemID;

  }

  public void setFoundDate(Date foundDate){

    this.foundDate = foundDate;
  }

  public void  setProvidedName(String providedName){

    this.providedName = providedName;

  }

  public void setFoundLocation(LocationModel){

    this.foundLocation = foundLocation;

  }

  public String getItemID(){

    return itemID;

  }

  public Date getFoundDate(){

    return foundDate;

  }

  public String getProvidedName(){

    return providedName;

  }

  public LocationModel getFoundLocation(){

    return foundLocation;

  }
}
