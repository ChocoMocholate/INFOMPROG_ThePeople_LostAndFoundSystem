public class ItemModel extends LostAndFoundEntity {

  private String itemID;
  private Date foundDate;
  private String providedName;

  ItemModel(String itemID, Date foundDate, String providedName, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription)  {

    super(itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription);

    this.itemID = itemID;
    this.foundDate = foundDate;
    this.providedName = providedName;

  }
}
