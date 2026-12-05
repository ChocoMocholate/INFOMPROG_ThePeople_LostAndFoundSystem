import java.util.ArrayList;

public class StaffModel extends AccountModel{
 
  private ArrayList<TicketModel> managedTickets;
  
  public StaffModel (String name, String email, int accountID,  String phoneNumber){

  super (name, email, accountID, phoneNumber);

  }

  public void setManagedTickets(ArrayList<TicketModel> managedTickets){

    this.managedTickets = managedTickets;

  }

  public ArrayList<TicketModel> setManagedTickets() {

    return managedTickets;

  }

  public ArrayList<TicketModel> getUnresolvedTickets() {

    ArrayList<TicketModel> unresolvedTickets = null;
    
    try {

      for (TicketModel ticket : managedTickets){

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

        if(!accessPoint.isStaffInvolvedTicket(ticketID, (String)accountID))

          involvedTickets.add(ticket);

      }
    }

    catch (Exception e){

      System.out.println("ERROR" + e.getMessage());

    }

    finally {

      return involvedTickets;

    }

    public ArrayList<ticketModel> getAllUnresolvedAndInvolvedTickets(){

      TicketModel invovledTickets = getInvolvedTickets();

      TicketModel unresolvedSubset = getUnresolvedTickets(involvedTickets);

      return unresolvedSubset;


    }

    public void joinTicket (String ticketID){

      try {
      TicketDataAccess accessPoint = new TicketDataAccess();

      boolean result accessPoint.insertIntoSubmittedTickets(ticketID, super.getAccountID());

      if (!result)

        throw new Exception("join ticket failed");

      }

      catch (Exception e){

        System.out.println()
      }

    }
  }
}
