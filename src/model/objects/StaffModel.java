package objects;

public class StaffModel extends AccountModel{

  //ArrayList<TicketModel> managedTickets;
    String filePlaceHolder;

    StaffModel (String name, String email, int accountID,  int phoneNumber, String filePlaceHolder){

    super.setName(name);
    super.setEmail(email);
    super.setAccountID(accountID);
    super.setPhoneNumber(phoneNumber);
    this.filePlaceHolder = filePlaceHolder;

  }
}
