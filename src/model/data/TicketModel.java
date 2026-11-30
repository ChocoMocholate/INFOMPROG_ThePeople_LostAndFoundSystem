package objects;

public class TicketModel {

  private String ticketID;
  private ItemType ticketType;
  private String itemColor;
  private String itemSize;
  private String itemHeight;
  private String itemShape;

  TicketModel (String ticketID, ItemType ticketType, String itemColor, String itemSize, String itemHeight, String itemShape){

    this.ticketID = ticketID;

    this.ticketType = ticketType;

    this.itemColor = itemColor;

    this.itemSize = itemSize;

    this.itemHeight = itemHeight;

    this.itemShape = itemShape;

  }

  public void setTicketType(ItemType ticketType){

    this.ticketType = ticketType;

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

  public String getTicketID(){

    return ticketID;

  }

  public ItemType getTicketType(){
    
    return ticketType;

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
}
