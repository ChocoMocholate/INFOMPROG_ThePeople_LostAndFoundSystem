import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;

public class AccountDataAccess extends DatabaseAccess {

  public boolean verifyLogin(String email) throws SQLException, ClassNotFoundException {
   
    String queriedString;
    boolean result = false;
 
    super.connectToDatabase();
 
    super.statement = super.connection.createStatement();
 
    super.results = statement.executeQuery("SELECT * FROM account" );

    while (results.next() && !result){ 

      queriedString = results.getString("email");
      if (queriedString.equals(email)) result = true;

    }

    super.connection.close();

    return result;
  }
  
  public String typeOfAccount(int accountID) throws SQLException, ClassNotFoundException {
 
    String accountType = "Error";
    super.connectToDatabase();
 
    super.statement = super.connection.createStatement();
 
    super.results = super.statement.executeQuery("SELECT * FROM account INNER JOIN operational_staff ON account.account_id = operational_staff.staff_id" );

    while (super.results.next()){

      //System.out.println(super.results.getString("name")); 
     if( super.results.getInt("staff_id") == accountID) accountType = "Staff";
     else accountType = "User";

    }

    super.connection.close();

    return accountType;
  }
  
}
