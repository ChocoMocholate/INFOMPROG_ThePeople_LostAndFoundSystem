package model;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;
import java.util.ArrayList;

public class AccountDataAccess extends DatabaseAccess {

  private String generateQueryString(String accountType) {

    try {

      if (accountType.equals("operational_staff"))

        return "operational_staff.staff_id";

      else if (accountType.equals("system_user"))

        return "system_user.user_id";

      else 
 
        throw new Exception("invalid account type");
 
    }

    catch (Exception e){

      super.printError(e);

    }

    return "null";
  }
  
  private String generateInsertString(String name, String email , String accountID, String phoneNumber){
  

    return "INSERT INTO account values(\'" + name + "\', \'" + email +  "\', \'" + phoneNumber + "\', \'" + accountID + "\')";

  }

  private String generateInsertStringStaff(String password, String accountID){
    
    return "INSERT INTO operational_staff values(\'" + password + "\', \'"   + accountID + "\')";

  }

  private String generateInsertStringUser(String accountID, String profession ){
    
    return "INSERT INTO system_user values(\'" + profession + "\', \'"   + accountID + "\')";

  }

  //METHOD #1
  public boolean verifyEmail(String email) {
 
    String queriedString;

    boolean result = false;

    try {

      //connect to database
      super.connectToDatabase();
 
      super.statement = super.connection.createStatement();
 
      //query database
      super.results = statement.executeQuery("SELECT email FROM account" );

      while (results.next() && !result){ 

        queriedString = results.getString("email");
 
        if (queriedString.equals(email)){ 

          result = true; //early return

        }
      }

      if (!result)

        throw new Exception("email not found");
    }

    catch (SQLException e){

      super.printError(e);
 
    }

    catch (Exception e){
      
      super.printError(e);

    }

    finally {
 
      super.closeOpenClasses();

    }

      return result;

  }
 
  //METHOD #2
  public UserModel verifyLogin(int idNumber, String email) {

    boolean isVerified = false;
    UserModel loggedInAccount = null;
    String accountID = "";

    if (!verifyEmail(email)) return null;

    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();
 
      super.results = super.statement.executeQuery("SELECT account_id FROM account WHERE account_id = " + Integer.toString(idNumber));

      while(super.results.next()){
        if (super.results.getInt("account_id") == idNumber && super.results.getString("email").equals(email))
          isVerified = true;

        accountID = results.getString("account_id");
      }

      loggedInAccount = (UserModel)fetchAccountData(accountID);
    }

    catch (SQLException e){

      super.printError(e);

    }

    finally {

      super.closeOpenClasses();
    }

      return loggedInAccount;

  }
  
  
  //METHOD #3
  public StaffModel verifyLogin(String accountPassword, String email) {
 
    boolean isVerified = false;
    StaffModel loggedInAccount = null;
    String accountID = "";

    if (!verifyEmail(email)) return null;
    
    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();
  
      super.results = super.statement.executeQuery("SELECT staff_password, staff_id FROM account INNER JOIN operational_staff ON account.account_id = operational_staff.staff_id WHERE staff_password LIKE\"" + accountPassword + "\"" );
  
      while(super.results.next()) {
        if  (accountPassword.equals(super.results.getString("staff_password"))) 
          isVerified = true;
        
        accountID = results.getString("staff_id");

      }

      loggedInAccount = (StaffModel)fetchAccountData(accountID);
    }

    catch (SQLException e){

      super.printError(e);

    }

    finally {

      super.closeOpenClasses();
    }
 
      return loggedInAccount;

  }

  public String typeOfAccount(String accountID) {
 
    String accountType = "NULL";
 
    try {
      super.connectToDatabase();
  
      super.statement = super.connection.createStatement();
  
      super.results = super.statement.executeQuery("SELECT staff_id FROM account INNER JOIN operational_staff ON account.account_id = operational_staff.staff_id" );

      while (super.results.next()){

      if( accountID.equals(super.results.getString("staff_id")))

        accountType = "operational_staff";

      else 

        accountType = "system_user";

      }
    }

    catch (SQLException e){

      super.printError(e);
    }

    finally{

      super.closeOpenClasses();

    }

      return accountType;
  }

  public AccountModel fetchAccountData(String accountID) {
    
    AccountModel accountResult = null;

    try {

      String accountType = typeOfAccount (accountID);
      String queryString = generateQueryString(accountType);

      super.connectToDatabase();
  
      super.statement = super.connection.createStatement();
  
      super.results = super.statement.executeQuery("SELECT * FROM account INNER JOIN " + accountType + " ON " + " account.account_id = " + queryString +" WHERE account_id = " + accountID);

      while (super.results.next()){

        if (super.results.getString("account_id") == accountID) {

          String name = super.results.getString("name");
          String email = super.results.getString("email");
          String phoneNumber = super.results.getString("phone_number");

          if(accountType.equals("system_user")){

            String profession = super.results.getString("profession");

            accountResult = new UserModel (profession, name, email, accountID, phoneNumber);

          }

          else{
  
            //insert ticketDataAccess here
            accountResult = new StaffModel(name, email, accountID, phoneNumber);

          }
        }
      }

  //  TESTING PRINT STATEMENTS
    }
    
    catch (SQLException e){

      super.printError(e);

    }

    finally{

      super.closeOpenClasses();

    }

      return accountResult;

  }

  public void inputNewAccount(AccountModel inputAccount, String typeOfAccount, String password){

    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      String name = inputAccount.getName();
      String email = inputAccount.getEmail();
      String accountID = inputAccount.getAccountID();
      String phoneNumber = inputAccount.getPhoneNumber();

      String query = generateInsertString(name, email, accountID, phoneNumber);

      int resultOne = statement.executeUpdate(query);

      if (typeOfAccount.equals("system_user")){

        String profession = ((UserModel)inputAccount).getProfession();
      
        query = generateInsertStringUser(accountID, profession);

      }

      else

        query = generateInsertStringStaff(password, accountID);
      
      int resultTwo = statement.executeUpdate(query);
      
      statement.executeQuery("COMMIT");

      if (resultOne > 0 && resultTwo > 0)

        System.out.println("insertion success");

      else

        throw new Exception ("insertion unsuccessful");
      
    }

    catch (SQLException e){

      super.printError(e);

    }

    catch (Exception e){

      super.printError(e);
      
    }

    finally {
      
      super.closeOpenClasses();

    }
  }

  public ArrayList<AccountModel> displayAllAccounts() {

    ArrayList<AccountModel> accountList = null;

    try {
      
      super.connectToDatabase();

      super.statement = super.connection.createStatement();
  
      super.results = super.statement.executeQuery("SELECT account_id FROM account");

      while (results.next()){

        AccountModel accountResult = fetchAccountData(results.getString("account_id"));

        accountList.add(accountResult);
        
      }

    }

    catch(SQLException e) {

      printError(e);

    }

    finally {

      super.closeOpenClasses();

    }

      return accountList;

  }
}
