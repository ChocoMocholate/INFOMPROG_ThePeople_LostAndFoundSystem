package model;

public class AccountModel{
  private String name;
  private String email;
  private String accountID;
  private String phoneNumber;

  public AccountModel() {
    
  }

  public AccountModel (String name, String email , String accountID, String phoneNumber){
    this.name = name;
    this.email = email;
    this.accountID = accountID;
    this.phoneNumber = phoneNumber;

  }

  public void setName (String name){

    this.name = name;

  }
  public void setEmail(String email){

    this.email = email;

  }
  public void setAccountID(String accountID){

    this.accountID = accountID;

  }
  public void setPhoneNumber(String phoneNumber){

    this.phoneNumber = phoneNumber;

  }

  public String getName (){

    return this.name;

  }
  public String getEmail(){

    return this.email;

  }
  public String getAccountID(){

    return this.accountID; 

  }
  public String getPhoneNumber(){

    return this.phoneNumber;

  }

}
