import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseAccess {

    private final String url = "jdbc:mariadb://localhost:3306/cbinfom_mco";
    private final String user = "antonio";
    private final String password = "1234";
    protected Connection connection;
    protected ResultSet results;
    protected Statement statement;

    protected void connectToDatabase() throws SQLException, ClassNotFoundException{
        

        Class.forName("org.mariadb.jdbc.Driver");
//        System.out.println("Driver Loaded");

        this.connection = DriverManager.getConnection(url,user,password);
 //       System.out.println("Connection Established");

        //return connection;
        

    }
}
