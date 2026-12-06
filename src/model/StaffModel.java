package model;

import java.util.ArrayList;

public class StaffModel extends AccountModel{
 
  private ArrayList<TicketModel> allTickets;

  public StaffModel() {
    super();
  }
  
  public StaffModel (String name, String email, int accountID,  String phoneNumber){

  super (name, email, accountID, phoneNumber);

  allTickets = new ArrayList<>();
  }

  public ArrayList<TicketModel> getAllTickets() {

    return managedTickets;

  }

  protected void getAllTicketsFromDatabase(){

    TicketDataAccess accessPoint = new TicketDataAccess();

    allTickets = accessPoint.ticketList();

  }

  public ArrayList<TicketModel> getUnresolvedTickets() {

    ArrayList<TicketModel> unresolvedTickets = null;
    
    try {

      for (TicketModel ticket : allTickets){

        if(!ticket.getIsResolved())

          unresolvedTickets.add(ticket);

      }
    }

    catch (Exception e){

      System.out.println("ERROR" + e.getMessage());

    }

    finally {

      return unresolvedTickets;

    }

  }

  public ArrayList<TicketModel> getUnresolvedTickets(ArrayList<TicketModel> involvedTickets) {

    ArrayList<TicketModel> unresolvedTickets = null;
    
    try {

      for (TicketModel ticket : involvedTickets){

        if(!ticket.getIsResolved())

          unresolvedTickets.add(ticket);

      }
    }

    catch (Exception e){

      System.out.println("ERROR" + e.getMessage());

    }

    finally {

      return unresolvedTickets;

    }

  }

  public ArrayList<TicketModel> getInvolvedTickets(){
      
    ArrayList<TicketModel> involvedTickets = null;

    TicketDataAccess accessPoint = new TicketDataAccess();
    
    try {

      for (TicketModel ticket : managedTickets){

        String ticketID = ticket.getTicketID();

        int accountID = super.getAccountID();

        if(!accessPoint.isStaffInvolvedTicket(ticketID, accountID))

          involvedTickets.add(ticket);

      }
    }

    catch (Exception e){

      System.out.println("ERROR" + e.getMessage());

    }

    finally {

      return involvedTickets;

    }
  }

  public ArrayList<ticketModel> getAllUnresolvedAndInvolvedTickets(){

    TicketModel invovledTickets = getInvolvedTickets();

    TicketModel unresolvedSubset = getUnresolvedTickets(involvedTickets);

    return unresolvedSubset;


  }

  public void joinTicket (String ticketID){

    try {
    TicketDataAccess accessPoint = new TicketDataAccess();

    boolean result = accessPoint.insertIntoSubmittedTickets(ticketID, super.getAccountID());

    if (!result)

      throw new Exception("join ticket failed");

    }

    catch (Exception e){

      //System.out.println()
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

      //System.out.println()
    }

  }

  public void changeItemStatus(String itemID){

    try {
      TicketDataAccess accessPoint = new ItemDataAccess();

      boolean result =  accessPoint.changeItemStatus(ticketID);

    if (!result)

      throw new Exception("join ticket failed");

    }

    catch (Exception e){

      //System.out.println()
    }

  }

  public ArrayList<ItemModel> getAllItems(){
    
    ItemDataAccess accessPoint = new ItemDataAccess();

    return accessPoint.itemList();
  }
  
}
