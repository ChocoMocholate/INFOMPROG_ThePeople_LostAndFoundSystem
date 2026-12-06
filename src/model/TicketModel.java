//package model;

public class TicketModel extends LostAndFoundEntity{

  private String ticketID;
  
  public TicketModel() {
      super();
  }

  public TicketModel (String ticketID, boolean isResolved, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, String date, LocationModel location){

    super(isResolved, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, date, location);

    this.ticketID = ticketID;

  }

  public TicketModel (String ticketID, boolean isResolved, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, LocationModel location){

    super(isResolved, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, location);

    this.ticketID = ticketID;

  }

  public String getTicketID() {

    return ticketID;

  }
}
