
public class UserModel extends AccountModel{

  String profession;
  ArrayList<TicketModel> submittedTickets;

  public UserModel (String profession, String name, String email, int accountID,  String phoneNumber){

    super (name, email, accountID, phoneNumber);
    this.profession = profession;

  }

  public void createTicket(){

    System.out.println("Instantiated Ticket");
  }

  public void setProfession(String profession){

    this.profession = profession;

  }

  public String getProfession(){

    return this.profession;

  }
}
