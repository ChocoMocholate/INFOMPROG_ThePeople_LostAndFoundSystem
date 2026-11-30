//import objects.AccountModel;
import objects.UserModel;
import objects.StaffModel;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Test {

  public static void main(String[] args) throws SQLException, ClassNotFoundException{
    String typeTest = "Failed";
    AccountDataAccess accessPoint = new AccountDataAccess();
    boolean resultSuccess = accessPoint.verifyEmail("kotlin_batumbakal@dlsu.edu.ph");
    boolean resultFailed =  accessPoint.verifyEmail("aaaaaaaaaaaa@dlsu.edu.ph");
    System.out.println("---EMAIL VERIFY TEST---");

    if (resultSuccess)

      System.out.println("Email Verified!");

    else 

      System.out.println("Test FAILED!") ;

    if (!resultFailed)

      System.out.println("Test Success: Email Not Invalid");

    else 

      System.out.println("Test FAILED!") ;
    
    System.out.println("---TYPE OF ACCOUNT TEST---");

    System.out.println("Expected: Staff");

    System.out.println("Actual: " + accessPoint.typeOfAccount(12578787));

    System.out.println("Expected: User");

    System.out.println("Actual: " + accessPoint.typeOfAccount(12599361));

    System.out.println("---VERIFY LOGIN TEST---");

    System.out.println("Verify User Login: ");

    if (accessPoint.verifyLogin(12599361, "jerry_dela_cruz@dlsu.edu.ph"))

      System.out.println("User Login Success!");

    else 

      System.out.println("FAILED");

    System.out.println("Verify Staff Login: ");

    if (accessPoint.verifyLogin("sql4life", "kotlin_batumbakal@dlsu.edu.ph"))

      System.out.println("Staff Login Success!");

    else 

      System.out.println("FAILED");
    
    System.out.println("---FETCH ACCOUNT DATA TEST---");


    System.out.println("Test FetchAccountData() for User");

    if (accessPoint.fetchAccountData(12233444) != null) 

      System.out.println("SUCCESS!");

    System.out.println("Test FetchAccountData() for Staff");

    if (accessPoint.fetchAccountData(12578787) != null) 

      System.out.println("SUCCESS!");
  }
}
