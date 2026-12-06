//package model;

public class TicketModel extends LostAndFoundEntity{

  private String ticketID;

  TicketModel (String ticketID, boolean isResolved, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, String date, LocationModel location){

    super(isResolved, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, date, location);

    this.ticketID = ticketID;

  }

  TicketModel (String ticketID, boolean isResolved, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, LocationModel location){

    super(isResolved, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, location);

    this.ticketID = ticketID;

  }

  public String getTicketID() {

    return ticketID;

  }
}
