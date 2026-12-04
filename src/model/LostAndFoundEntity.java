import java.time.LocalDate;

public abstract class LostAndFoundEntity {

  private ItemType itemType;
  private String itemColor;
  private String itemSize;
  private String itemHeight;
  private String itemShape;
  private String itemDescription
  private String itemDate

  LostAndFoundEntity (ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, String itemDate) {

    this.itemType = itemType;

    this.itemColor = itemColor;

    this.itemSize = itemSize;

    this.itemHeight = itemHeight;

    this.itemShape = itemShape;

    this.itemDescription = itemDescription;

    this.itemDate = itemDate;

  }

  public void generateDate(){
    
    LocalDate myObj = LocalDate.now(); // Create a date object

    String stringDate = myObj.toString();

    this.date = stringDate;

  }

  

  public void setItemType(ItemType itemType){

    this.itemType = itemType;

  }

  public void setItemColor(String itemColor){

    this.itemColor = itemColor;
    
  }

  public void setItemSize(String itemSize){

    this.itemSize = itemSize;

  }

  public void setItemHeight(String itemHeight){

    this.itemHeight= itemHeight;

  }

  public void setItemShape(String itemShape){

    this.itemShape = itemShape;
    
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

    return this.date;

  }

}
