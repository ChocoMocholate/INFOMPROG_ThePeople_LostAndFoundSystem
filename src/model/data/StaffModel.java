package objects;

public class StaffModel extends AccountModel{
  

  //ArrayList<TicketModel> managedTickets;
    String filePlaceHolder;

    public StaffModel (String name, String email, int accountID,  String phoneNumber, String filePlaceHolder){

    super (name, email, accountID, phoneNumber);
    this.filePlaceHolder = filePlaceHolder;

  }
}
