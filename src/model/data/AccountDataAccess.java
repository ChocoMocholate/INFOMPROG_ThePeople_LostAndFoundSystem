//import objects.AccountModel;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;

public class AccountDataAccess extends DatabaseAccess {
  

  //remember to change in the test file
  public boolean verifyEmail(String email) throws SQLException, ClassNotFoundException {
 
    String queriedString;
    boolean result = false;
 
    //connect to database
    super.connectToDatabase();
 
    super.statement = super.connection.createStatement();
 
    //query database
    super.results = statement.executeQuery("SELECT email FROM account" );

    while (results.next() && !result){ 

      queriedString = results.getString("email");
      if (queriedString.equals(email)) result = true;

    }

    super.connection.close();

    return result;
  }
 
  public boolean verifyLogin (int idNumber, String email)throws SQLException, ClassNotFoundException {

 
    boolean isVerified = false;
    if (!verifyEmail(email)) return false;

    super.connectToDatabase();

    super.statement = super.connection.createStatement();
 
    super.results = super.statement.executeQuery("SELECT account_id FROM account WHERE account_id = " + Integer.toString(idNumber));

    while(super.results.next()) if (super.results.getInt("account_id") == idNumber) isVerified = true;

    super.connection.close();

    return isVerified;
  }

  public boolean verifyLogin (String accountPassword, String email)throws SQLException, ClassNotFoundException {
 
    boolean isVerified = false;
    if (!verifyEmail(email)) return false;

    super.connectToDatabase();

    super.statement = super.connection.createStatement();
 
    super.results = super.statement.executeQuery("SELECT staff_password FROM account INNER JOIN operational_staff ON account.account_id = operational_staff.staff_id WHERE staff_password LIKE\"" + accountPassword + "\"" );
  
    while(super.results.next()) if  (accountPassword.equals(super.results.getString("staff_password"))) isVerified = true;

    super.connection.close();

    return isVerified;
  }

  public String typeOfAccount(int accountID) throws SQLException, ClassNotFoundException {
 
    String accountType = "Error";
    super.connectToDatabase();
 
    super.statement = super.connection.createStatement();
 
    super.results = super.statement.executeQuery("SELECT staff_id FROM account INNER JOIN operational_staff ON account.account_id = operational_staff.staff_id" );

    while (super.results.next()){

      //System.out.println(super.results.getString("name")); 
     if( super.results.getInt("staff_id") == accountID) accountType = "Staff";
     else accountType = "User";

    }

    super.connection.close();

    return accountType;
  }

  
}
