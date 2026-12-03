import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

public class Test {

  public static void main(String[] args) throws SQLException, ClassNotFoundException{
    String typeTest = "Failed";
    AccountDataAccess accessPoint = new AccountDataAccess();
    boolean resultSuccess = accessPoint.verifyEmail("kotlin_batumbakal@dlsu.edu.ph");
    boolean resultFailed =  accessPoint.verifyEmail("aaaaaaaaaaaa@dlsu.edu.ph");

    System.out.println("---[ACCOUNT MODEL/DATA ACCESS TESTING]---");
    System.out.println("\n\n");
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

    System.out.println("---INSERT NEW ACCOUNT TEST---");

    AccountModel newStaff = new StaffModel("Murakami Dela Pena", "murakami_dela_pena@dlsu.edu.ph", 12198765, "9444324506", "NOTAHGN");
    AccountModel newUser = new UserModel("faculty", "Ned Russin", "ned_russin@dlsu.edu.ph", 12227314, "9272727272");

    System.out.println("Staff Result: ");
    accessPoint.inputNewAccount(newStaff, "operational_staff", "i_LOVE_prog_THREE");

    System.out.println("User Result: ");
    accessPoint.inputNewAccount(newUser, "system_user", "n/a");
    
    System.out.println("\n\n");
    System.out.println("---[TICKET MODEL/DATA ACCESS TESTING]---");
    System.out.println("\n\n");

    TicketDataAccess ticketAccessPoint = new TicketDataAccess();

    String ticketID; 
    ItemType ticketType;
    String itemColor;
    String itemSize;
    String itemHeight;
    String itemShape;


    ArrayList<TicketModel> listOfTickets = ticketAccessPoint.ticketList();

    int i = 1;

    String countInString;

    System.out.println("---INSERT/LIST TICKET TEST---");
    
 //   TicketModel ticketInput = new TicketModel ("1256677706092025", ItemType.BOTTLES, "uhh maybe highlighter yellow", "a lil too big", "taller than robert pattinson", "40x2 verities");

  //  ticketAccessPoint.inputNewTicket(ticketInput);
    
    for (TicketModel ticket : listOfTickets){

      ticketID = ticket.getTicketID();
      ticketType = ticket.getTicketType();
      itemColor = ticket.getItemColor();
      itemSize = ticket.getItemSize();
      itemHeight = ticket.getItemHeight();
      itemShape = ticket.getItemShape();

      countInString = Integer.toString(i);

      System.out.println("ticket #" + countInString);
      System.out.println("ticket ID: "+  ticketID);
      System.out.println("ticket type: " + ticketType.name());
      System.out.println("item color: " + itemColor);
      System.out.println("item size: " + itemSize);
      System.out.println("item height: " + itemHeight);
      System.out.println("item shape: " + itemShape);

      i++;
    }

    System.out.println("---SPECIFIC DATA ACCESS TEST---");


    TicketModel ticketQueryResult = ticketAccessPoint.ticketData(12578787);

    ticketID = ticketQueryResult.getTicketID();
    ticketType = ticketQueryResult.getTicketType();
    itemColor = ticketQueryResult.getItemColor();
    itemSize = ticketQueryResult.getItemSize();
    itemHeight = ticketQueryResult.getItemHeight();
    itemShape = ticketQueryResult.getItemShape();

    System.out.println("Ticket Query Result: ");

    System.out.println("ticket ID: "+  ticketID);
    System.out.println("ticket type: " + ticketType.name());
    System.out.println("item color: " + itemColor);
    System.out.println("item size: " + itemSize);
    System.out.println("item height: " + itemHeight);
    System.out.println("item shape: " + itemShape);

    TicketModel ticketQueryResultString = ticketAccessPoint.ticketData("12566777");

    ticketID = ticketQueryResultString.getTicketID();
    ticketType = ticketQueryResultString.getTicketType();
    itemColor = ticketQueryResultString.getItemColor();
    itemSize = ticketQueryResultString.getItemSize();
    itemHeight = ticketQueryResultString.getItemHeight();
    itemShape = ticketQueryResultString.getItemShape();

    System.out.println("Ticket Query Result: ");

    System.out.println("ticket ID: "+  ticketID);
    System.out.println("ticket type: " + ticketType.name());
    System.out.println("item color: " + itemColor);
    System.out.println("item size: " + itemSize);
    System.out.println("item height: " + itemHeight);
    System.out.println("item shape: " + itemShape);


    
  }
}
