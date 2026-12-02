public class TicketModel extends LostAndFoundEntity{

  private String ticketID;

  TicketModel (String ticketID, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription){

    super(itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription);

    this.ticketID;

  }


  public String getTicketID(){

    return ticketID;

  }
}
