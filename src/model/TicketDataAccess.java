import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.time.LocalDate;

public class TicketDataAccess extends DatabaseAccess {
 

  private formatNumItem(int n){
    
    String stringNum = Integer.toString(n);
    
    if (n < 10)
      return "000" + stringNum;

    if (n >= 10)
      return "00" + stringNum;

    if (n >= 100)
      return "0" + stringNum;
  }

  private String generateDate(){

    LocalDate dateToday= LocalDate.now(); // Create a date object

    String stringDate = dateToday.toString();

    String[] splitDate = stringDate.split("-");

    return splitDate[0] + splitDate[1] + splitDate[2];

  }
  private String generateInsertString(String ticketID, String date, ItemType ticketType, String itemColor, String itemSize, String itemHeight, String itemShape){

    return "INSERT INTO ticket values(\'" + ticketID + "\', \'" + date + "\', \'FALSE\', \'"  + ticketType.name() +  "\', \'" + itemColor + "\', \'" + itemSize + "\', \'" + itemHeight + "\', \'" + itemShape + "\')";

  }

  private String generateInsertString(String ticketID, String userID){

    return "INSERT INTO submitted_tickets VALUES(\'" + ticketID + "\', 'NULL', \'" + userID + "\')"

  }

  private String generateInsertString(String ticketID, String userID, String staffID){

    return "INSERT INTO submitted_tickets VALUES(\'" + ticketID + "\'," + staffID + " , \'" + userID + "\')"

  }

  private generateUpdateString(String ticketID){

    return "UDPATE Tickets SET is_sold = TRUE WHERE ticker_id =" + ticketID;

  }

  /*
   *    TODO 
   *        - List tickets in User/Ticket POV
   *        - List unsolved and resolved
   *        - List  basta active and history 
   *        - Staff gets to sort by solved unsolved etc
   *        - Join Ticket (insert staff id into relationship schema of the ticket)
   *        - Add ticket by user ONLY check if ticket exists (once per day lang)
   *
   *
   *
   *
   *
   *
   *
   */ 
  public ArrayList<TicketModel> ticketList(){

    ArrayList<TicketModel> tickets = new ArrayList<>();

    try{

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      super.results = statement.executeQuery("SELECT * FROM ticket" );

      while (results.next()){

        String ticketID = results.getString("ticket_id");
        ItemType ticketType = ItemType.valueOf(results.getString("ticket_type"));
        String itemColor = results.getString("item_color");
        String itemSize = results.getString("item_size");
        String itemHeight = results.getString("item_height");
        String itemShape = results.getString("item_shape");

        tickets.add(new TicketModel(ticketID, ticketType, itemColor, itemSize, itemHeight, itemShape));

      }
    }

    catch (SQLException e){

      super.printError(e);

    }

    finally {
      
      super.closeOpenClasses();

      return tickets;

    }
  }

  public ArrayList<TicketModel> userTicketData(int userID){

    ArrayList<TicketModel> ticketResult = null;

    String idLookup = Integer.toString(userID);
 

    try{

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      super.results = statement.executeQuery("SELECT * FROM ticket" );

      while (results.next()){

        String ticketID = results.getString("ticket_id");

        String resultID = ticketID.substring(0, 8);
        
        if (idLookup.equals(resultID)){

          ItemType ticketType = ItemType.valueOf(results.getString("ticket_type"));
          String itemColor = results.getString("item_color");
          String itemSize = results.getString("item_size");
          String itemHeight = results.getString("item_height");
          String itemShape = results.getString("item_shape");

          ticketResult.add(new TicketModel(ticketID, ticketType, itemColor, itemSize, itemHeight, itemShape));
        }

      }
    }

    catch (SQLException e){

      super.printError(e);

    }

    finally {
      
      super.closeOpenClasses();

      return ticketResult;

    }

  }

  public void inputNewTicket(LostAndFoundEntity inputTicket){

    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      inputTicket.generateDate();

      String ticketID = ((TicketModel)inputTicket).getTicketID();
      String submissionDate = inputTicket.getDate();
      ItemType ticketType = inputTicket.getTicketType();
      String itemColor = inputTicket.getItemColor();
      String itemSize = inputTicket.getItemSize();
      String itemHeight = inputTicket.getItemHeight();
      String itemShape = inputTicket.getItemShape();
      
      
      String query = generateInsertString(ticketID, submissionDate, ticketType, itemColor, itemSize, itemHeight, itemShape);
      
      int result = super.statement.executeUpdate(query);


      boolean resultSecond = insertIntoSubmittedTicket(ticketID)

      super.statement.executeUdpate("COMMIT");

      if (result > 0 && resultSecond)  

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

  public void updateTicketStatus(String ticketID){
    
    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      String query = generateUpdateString(ticketID);

      if (result > 0)

        System.out.println("update success!");

      else

        throw new Exception ("update unsuccessful");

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

  private boolean insertIntoSubmittedTicket(String ticketID){

    boolean result = false;   

    try {     

      String userID = ticketID.substring(0, 8);

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      String query = generateInsertString(ticketID, userID);
      
      int result = super.statement.executeUdpate(query);

      if (result > 0)
        result = true;
        System.out.println("update success!");

      else

        throw new Exception ("update unsuccessful");
    }

    catch (SQLException e){

      super.printError(e);

    }

    catch (Exception e){

      super.printError(e);
      
    }

    finally {
      
      super.closeOpenClasses();

      return result;

    }
  }

  private boolean insertIntoSubmittedTicket(String ticketID, String staffID){

    boolean result = false;   

    try {     

      String userID: 

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      super.results = super.statement.executeQuery("SELECT user_id FROM submitted_tickets WHERE ticket_id = " + ticketID);

      while (results.next())

        userID = results.getString("user_id");


      String query = generateInsertString(ticketID, userID, staffID);

      int insert = super.statement.executeUdpate(query);

      super.statement.executeQuery("COMMIT");

      if (insert > 0)

        result = true;

        System.out.println("update success!");

      else

        throw new Exception ("update unsuccessful");
    }

    catch (SQLException e){

      super.printError(e);

    }

    catch (Exception e){

      super.printError(e);
      
    }

    finally {
      
      super.closeOpenClasses();

      return result;

    }
  }
  
  public boolean isStaffInvolvedTicket(String ticketID, String accountID) {


    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();


      super.results = super.statement.executeUdpate("SELECT staff_id FROM submitted_tickets WHERE (staff_id = " + accountID + ") AND (ticker_id = " + ticketID);

      while(results.next()){

        if (ticketIDQuery.equals(results.getString("ticket_id")))

          return true;
      }
    }

    catch (SQLException e){

      super.printError(e);

    }

    finally {

      super.closeOpenClasses();

    }

    return false;

  }

  public boolean checkUserLimit(String userID) {

    try {
      
      String ticketIDQuery = userID + generateDate(); 

      super.connectToDatabase();

      super.statement = super.connection.createStatement();


       super.results = super.statement.executeUdpate("SELECT ticket_id FROM submitted_tickets WHERE ticket_id =" + ticketIDQuery);

      while(results.next()){

        if (ticketIDQuery.equals(results.getString("ticket_id")))

          return true;
      }
    }

    catch (SQLException e){

      super.printError(e);

    }

    finally {

      super.closeOpenClasses();

    }

    return false;
  }
}
