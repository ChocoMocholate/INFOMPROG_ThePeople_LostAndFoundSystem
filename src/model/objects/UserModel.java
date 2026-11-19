package objects;

public class UserModel extends AccountModel{

  String profession;

  UserModel (String name, String email, int accountID,  int phoneNumber, String profession){

    super.setName(name);
    super.setEmail(email);
    super.setAccountID(accountID);
    super.setPhoneNumber(phoneNumber);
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
