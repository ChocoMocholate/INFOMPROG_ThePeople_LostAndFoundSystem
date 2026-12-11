package model;

import java.util.ArrayList;

public class StaffModel extends AccountModel implements ErrorLocation {
 
  private ArrayList<TicketModel> allTickets;

  public StaffModel() {
    super();
  }
  
  public StaffModel (String name, String email, String accountID,  String phoneNumber){

  super (name, email, accountID, phoneNumber);

  allTickets = new ArrayList<>();
  }

  public ArrayList<TicketModel> getAllTickets() {

    return allTickets;

  }

  public String errorLocation(){

    return "ERROR FROM USER MODEL";
  }

  private String printError(Exception e) {

    return errorLocation() + e.getMessage();

  }

  public ArrayList<TicketModel> getAllTicketsFromDatabase(){

    TicketDataAccess accessPoint = new TicketDataAccess();

    allTickets = accessPoint.ticketList();

    return allTickets;

  }

  public ArrayList<TicketModel> getUnresolvedTickets() {

    ArrayList<TicketModel> unresolvedTickets = null;
    
    try {

      for (TicketModel ticket : allTickets){

        if(!ticket.getStatus())

          unresolvedTickets.add(ticket);

      }
    }

    catch (Exception e){

      printError(e);
    }

      return unresolvedTickets;

  }

  public ArrayList<TicketModel> getUnresolvedTickets(ArrayList<TicketModel> involvedTickets) {

    ArrayList<TicketModel> unresolvedTickets = new ArrayList<>();
    
    try {

      for (TicketModel ticket : involvedTickets){

        if(!ticket.getStatus())

          unresolvedTickets.add(ticket);

      }
    }

    catch (Exception e){

      printError(e);
    }

      return unresolvedTickets;

  }

  public ArrayList<TicketModel> getInvolvedTickets(){
      
    ArrayList<TicketModel> involvedTickets = null;

    TicketDataAccess accessPoint = new TicketDataAccess();
    
    try {

      for (TicketModel ticket : allTickets){

        String ticketID = ticket.getTicketID();

        String accountID = super.getAccountID();

        if(!accessPoint.isStaffInvolvedTicket(ticketID, accountID))

          involvedTickets.add(ticket);

      }
    }

    catch (Exception e){

      printError(e);
    }

      return involvedTickets;

  }

  public ArrayList<TicketModel> getAllUnresolvedAndInvolvedTickets(){

    ArrayList<TicketModel> involvedTickets = getInvolvedTickets();

    ArrayList<TicketModel> unresolvedSubset = getUnresolvedTickets(involvedTickets);

    return unresolvedSubset;


  }

  public void joinTicket (String ticketID){

    try {
    TicketDataAccess accessPoint = new TicketDataAccess();

    boolean result = accessPoint.insertIntoSubmittedTicket(ticketID, super.getAccountID());

    if (!result)

      throw new Exception("join ticket failed");

    }

    catch (Exception e){
      
      printError(e);
    }

  }

  public void changeTicketStatus(String ticketID){

    try {
      TicketDataAccess accessPoint = new TicketDataAccess();

      boolean result =  accessPoint.changeTicketStatus(ticketID);

    if (!result)

      throw new Exception("join ticket failed");

    }

    catch (Exception e){

      printError(e);
    }

  }

  public void changeTicketStatus(String ticketID, String status){

    try {
      TicketDataAccess accessPoint = new TicketDataAccess();

      boolean result =  accessPoint.changeTicketStatus(ticketID, status);

    if (!result)

      throw new Exception("join ticket failed");

    }

    catch (Exception e){

      printError(e);
    }

  }

  public void changeItemStatus(String itemID){

    try {
      ItemDataAccess accessPoint = new ItemDataAccess();

      boolean result =  accessPoint.changeItemStatus(itemID);

    if (!result)

      throw new Exception("join ticket failed");

    }

    catch (Exception e){

      printError(e);
    }

  }

  public void changeItemStatus(String itemID, String status){

    try {
      ItemDataAccess accessPoint = new ItemDataAccess();

      boolean result =  accessPoint.changeItemStatus(itemID, status);

    if (!result)

      throw new Exception("join ticket failed");

    }

    catch (Exception e){

      printError(e);
    }

  }

  public ArrayList<ItemModel> getAllItems(){
    
    ItemDataAccess accessPoint = new ItemDataAccess();

    return accessPoint.itemList();
  }

  public void insertItem(LostAndFoundEntity inputItem) {

    ItemDataAccess accessPoint = new ItemDataAccess();

    accessPoint.inputNewItem(inputItem);
  }


  
}
