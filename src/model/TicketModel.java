package model;

public class TicketModel extends LostAndFoundEntity{

  private String ticketID;
  private String userID;
  
  public TicketModel() {
      super();
  }

  public TicketModel (String ticketID, boolean isResolved, ItemType itemType, 
    String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, 
    String date, LocationModel location, String user_ID
  ) {

    super(isResolved, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, date, location);

    this.ticketID = ticketID;
    this.userID = user_ID;

  }

  public TicketModel (String ticketID, boolean isResolved, ItemType itemType, String itemColor, 
    String itemSize, String itemHeight, String itemShape, String itemDescription, LocationModel location, UserModel user){

    super(isResolved, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, location);

    this.ticketID = ticketID;

  }

  public String getTicketID() {

    return ticketID;

  }

  public String getUserID() {
    return userID;
  }
}
