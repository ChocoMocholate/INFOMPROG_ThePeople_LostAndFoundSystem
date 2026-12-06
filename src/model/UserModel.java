import java.util.ArrayList;

public class UserModel extends AccountModel {

  private String profession;

  public UserModel() {
    super();
  }

  public UserModel (String profession, String name, String email, String accountID,  String phoneNumber){

    super (name, email, accountID, phoneNumber);
    this.profession = profession;

  }

  public void setProfession(String profession){

    this.profession = profession;

  }

  public String getProfession(){

    return this.profession;

  }

  public boolean createTicket(TicketModel newTicket){
    
    try {

      TicketDataAccess accessPoint = new TicketDataAccess();
      
      if(accessPoint.checkUserLimit(super.getAccountID()))

        accessPoint.inputNewTicket((LostAndFoundEntity)newTicket);

      else {

        throw new Exception("ticket limit reached!");

      }


    }

    catch (Exception e){
      //implement laturr
    }

    return true;
    
  }



  public ArrayList<TicketModel> listTicketsFromUser(){
    
    ArrayList<TicketModel> userTickets = new ArrayList<>();

    try {

      TicketDataAccess accessPoint = new TicketDataAccess();
      
      String userID = super.getAccountID();

        
      userTickets = accessPoint.userTicketData(userID);

    }

    catch(Exception e ) {

        //IMPLEMENT FOR INTERFACE LATER
    }

    finally{

      return userTickets;
    }
  }


  public ArrayList<TicketModel> getUnresolvedTicketsFromUser(ArrayList<TicketModel> userTickets) {

    ArrayList<TicketModel> unresolvedTickets = null;
    
    try {

      for (TicketModel ticket : userTickets){

        if(!ticket.getStatus())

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
}
