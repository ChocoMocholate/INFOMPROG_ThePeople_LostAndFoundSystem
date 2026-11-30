import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class DatabaseAccess {

    private static final String url = "jdbc:mariadb://localhost:3306/cbinfom_mco";
    private static final String user = "antonio";
    private static final String password = "1234";
    protected Connection connection;
    protected ResultSet results;
    protected Statement statement;

    protected void connectToDatabase() {

      try {

        Class.forName("org.mariadb.jdbc.Driver");

        connection = DriverManager.getConnection(url,user,password);

      } catch (ClassNotFoundException e){

        System.out.println("ERROR: JDBC driver not found :(");

      } catch (SQLException e){

        System.out.println("ERROR:" + e.getMessage());

      }

    }

    protected void closeOpenClasses(){

      try {

        connection.close();

        statement.close();

        results.close();

      }

      catch (SQLException e){

        System.out.println("ERROR:" + e.getMessage());
      }
      catch (Exception e){

        System.out.println("ERROR:" + e.getMessage());
      }
    }

    //protected abstract String generateInsertString();

    protected void printError(SQLException e){

      System.out.println("ERROR: " + e.getMessage());

    }

    protected void printError(Exception e){

      System.out.println("UNEXPECTED ERROR: " + e.getMessage());

    }

}
