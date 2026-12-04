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
}
