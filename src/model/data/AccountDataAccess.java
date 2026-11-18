import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;

public class AccountDataAccess extends DatabaseAccess {

  public boolean verifyLogin() throws SQLException, ClassNotFoundException {
    
    boolean result; 
    String table = "instructor";
    connectToDatabase();
    
    Statement statement = super.connection.createStatement();
    
    ResultSet results = statement.executeQuery("SELECT * FROM " + table);

    while (results.next()){ 

      System.out.println(results.getString("name")); 

    }


    result = true;

    super.connection.close();

    return result;
  }


}
