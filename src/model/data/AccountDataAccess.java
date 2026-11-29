import objects.AccountModel;
import objects.UserModel;
import objects.StaffModel;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;

public class AccountDataAccess extends DatabaseAccess {

  //helper method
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

          result = true;

        }

        else if (queriedString == null)

          throw new Exception("email not found");

      }
    }

    catch (SQLException e){

        System.out.println("ERROR: " + e.getMessage());
 
    }

    catch (Exception e){

      System.out.println("UNEXPECTED ERROR: " + e.getMessage());

    }

    finally {

        super.closeOpenClasses();

        return result;

    }
  }

  private String generateQueryString(String accountType){

    try {

      if (accountType.equals("operational_staff"))

        return "operational_staff.staff_id";

      else if (accountType.equals("system_user"))

        return "system_user.user_id";

      else 
 
        throw new Exception("invalid account type");
 
    }

    catch (Exception e){

      System.out.println("ERROR: " + e.getMessage());
    }

    return "null";
  }
 
  public boolean verifyLogin(int idNumber, String email) {

    boolean isVerified = false;
 
    if (!verifyEmail(email)) return false;

    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();
 
      super.results = super.statement.executeQuery("SELECT account_id FROM account WHERE account_id = " + Integer.toString(idNumber));

      while(super.results.next()) if (super.results.getInt("account_id") == idNumber) isVerified = true;

      super.closeOpenClasses();

    }

    catch (SQLException e){

      System.out.println("ERROR: " + e.getMessage());

    }

    finally {

      super.closeOpenClasses();

      return isVerified;


    }
  }
  

  public boolean verifyLogin(String accountPassword, String email) {
 
    boolean isVerified = false;
 
    if (!verifyEmail(email)) return false;
    
    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();
  
      super.results = super.statement.executeQuery("SELECT staff_password FROM account INNER JOIN operational_staff ON account.account_id = operational_staff.staff_id WHERE staff_password LIKE\"" + accountPassword + "\"" );
  
      while(super.results.next()) if  (accountPassword.equals(super.results.getString("staff_password"))) isVerified = true;

      super.closeOpenClasses();

    }

    catch (SQLException e){

      System.out.println("ERROR: " + e.getMessage());

    }

    finally {

      super.closeOpenClasses();

      super.closeOpenClasses();
      return isVerified;


    }
  }

  public String typeOfAccount(int accountID) throws SQLException, ClassNotFoundException {
 
    String accountType = "NULL";
 
    try {
      super.connectToDatabase();
  
      super.statement = super.connection.createStatement();
  
      super.results = super.statement.executeQuery("SELECT staff_id FROM account INNER JOIN operational_staff ON account.account_id = operational_staff.staff_id" );

      while (super.results.next()){

        //System.out.println(super.results.getString("name")); 
      if( super.results.getInt("staff_id") == accountID) accountType = "operational_staff";
      else accountType = "system_user";

      }
    }

    catch (SQLException e){

      System.out.println("ERROR: " + e.getMessage());
    }

    finally{

      super.closeOpenClasses();

      return accountType;

    }
  }

  public AccountModel fetchAccountData(int idNumber) {
    
    AccountModel accountResult = null;

    try {

      String accountType = typeOfAccount (idNumber);
      String queryString = generateQueryString(accountType);

      super.connectToDatabase();
  
      super.statement = super.connection.createStatement();
  
      super.results = super.statement.executeQuery("SELECT * FROM account INNER JOIN " + accountType + " ON " + " account.account_id = " + queryString +" WHERE account_id = " + idNumber);

      while (super.results.next()){

        if (super.results.getInt("account_id") == idNumber) {

          String name = super.results.getString("name");

          String email = super.results.getString("email");

          int accountID = super.results.getInt("account_id");

          String phoneNumber = super.results.getString("phone_number");

          if(accountType.equals("system_user")){

            String profession = super.results.getString("profession");

            accountResult = new UserModel (profession, name, email, accountID, phoneNumber);

          }

          else{
  
            //insert ticketDataAccess here
            accountResult = new StaffModel(name, email, accountID, phoneNumber, "Place Holder");

          }
        }
      }

  //  TESTING PRINT STATEMENTS
      System.out.println("[DATA]");
      System.out.println(accountResult.getName());
      System.out.println(Integer.toString(accountResult.getAccountID()));
      System.out.println(accountResult.getPhoneNumber());
      System.out.println(accountResult.getEmail());
      if(accountType.equals("system_user")) System.out.println(((UserModel)accountResult).getProfession());
    }
    
    catch (SQLException e){

      System.out.println("ERROR: " + e.getMessage());

    }

    finally{

    super.closeOpenClasses();

    return accountResult;

    }
  }
}
