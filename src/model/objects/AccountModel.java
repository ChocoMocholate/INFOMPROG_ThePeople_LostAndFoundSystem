package objects;

public class AccountModel{
  private String name;
  private String email;
  private int accountID;
  private int  phoneNumber;

 // AccountModel (String name, String email , int accountID, int phoneNumber){
   // this.name = name;
    //this.email = email;
    //this.accountID = accountID;
    //this. phoneNumber = phoneNumber;

  //}
  public void inputChat(){

    System.out.println("We are chatting");
  }

  public void setName (String name){

    this.name = name;

  }
  public void setEmail(String email){

    this.email = email;

  }
  public void setAccountID(int accountID){

    this.accountID = accountID;

  }
  public void setPhoneNumber(int phoneNumber){

    this.phoneNumber = phoneNumber;

  }

  public String getName (){

    return this.name;

  }
  public String setEmail(){

    return this.email;

  }
  public int setAccountID(){

    return this.accountID; 

  }
  public int setPhoneNumber(){

    return this.phoneNumber;

  }

}
