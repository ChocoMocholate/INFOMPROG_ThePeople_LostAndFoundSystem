public class TicketModel extends LostAndFoundEntity{

  private String ticketID;
  private boolean isResolved;
  private location;

  TicketModel (String ticketID, boolean isResolved, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, date){

    super(itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, date);

    this.ticketID = ticketID;

    this.isResolved = isResolved;

  }

  public boolean getIsResolved() {

    return isResolved;

  }
  public String getTicketID() {

    return ticketID;

  }
}
