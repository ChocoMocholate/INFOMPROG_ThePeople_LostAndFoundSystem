import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.time.LocalDate;

public class TicketDataAccess extends DatabaseAccess {
  
//  @Override
//

  private String generateInsertString(String ticketID, String date, ItemType ticketType, String itemColor, String itemSize, String itemHeight, String itemShape){

    return "INSERT INTO ticket values(\'" + ticketID + "\', \'" + date + "\', \'FALSE\', \'"  + ticketType.name() +  "\', \'" + itemColor + "\', \'" + itemSize + "\', \'" + itemHeight + "\', \'" + itemShape + "\')";

  }

  private String generateInsertString(String ticketID, String userID){

    return "INSERT INTO submitted_tickets VALUES(\'" + ticketID + "\', 'NULL', \'" + userID + "\')"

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

  public TicketModel ticketData(int userID){

    TicketModel ticketResult = null;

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

          ticketResult = new TicketModel(ticketID, ticketType, itemColor, itemSize, itemHeight, itemShape);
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

  public TicketModel ticketData(String idLookup){

    TicketModel ticketResult = null;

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

          ticketResult = new TicketModel(ticketID, ticketType, itemColor, itemSize, itemHeight, itemShape);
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
}
