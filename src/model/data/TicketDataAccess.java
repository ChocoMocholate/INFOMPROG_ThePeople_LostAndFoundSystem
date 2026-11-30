import objects.TicketModel;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;
import java.util.ArrayList;

public class TicketDataAccess extends DataAccess {
  
  @Override
  protected abstract String generateInsertString(String ticketID, ItemType ticketType, String itemColor, String itemSize, String itemHeight, String itemShape){

    return "INSERT INTO ticket values(\'" + ticketID + "\', \'" + ticketType.name() +  "\', \'" + itemColor + "\', \'" + itemSize + "\', \'" + itemHeight + "\', \'" + itemShape + "\')";

  }
  public ArrayList<TicketModel> TicketList(){

    ArrayList<TicketModel> tickets = new ArrayList<>();

    try{

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      super.results = statement.executeQuery("SELECT * FROM ticket" );

      while (results.next()){

        String ticketID = results.getInt("ticket_id");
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

  public ticketModel ticketDataAccess(int userID){

    ticketModel ticketResult = null;

    String idLookup = Integer.toString(userID);
 

    try{

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      super.results = statement.executeQuery("SELECT * FROM ticket" );

      while (results.next()){

        String ticketID = results.getInt("ticket_id");

        String resultID = ticketID.substring(0, 7);

        if (idLookup.equals(resultID)){

          String ticketID = results.getInt("ticket_id");
          ItemType ticketType = ItemType.valueOf(results.getString("ticket_type"));
          String itemColor = results.getInt("item_color");
          String itemSize = results.getInt("item_size");
          String itemHeight = results.getInt("item_height");
          String itemShape = results.getInt("item_shape");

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

  public ticketModel ticketDataAccess(String idLookup){

    ticketModel ticketResult = null;

    try{

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      super.results = statement.executeQuery("SELECT * FROM ticket" );

      while (results.next()){

        String ticketID = results.getInt("ticket_id");

        String resultID = ticketID.substring(0, 7);

        if (idLookup.equals(resultID)){

          String ticketID = results.getInt("ticket_id");
          ItemType ticketType = ItemType.valueOf(results.getString("ticket_type"));
          String itemColor = results.getInt("item_color");
          String itemSize = results.getInt("item_size");
          String itemHeight = results.getInt("item_height");
          String itemShape = results.getInt("item_shape");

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

  public void inputNewTicket(TicketModel inputTicket){

    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      String ticketID = inputTicket.getTicketID();
      ItemType ticketType = inputTicket.getTicketID();
      String itemColor = inputTicket.getItemColor();
      String itemSize = inputTicket.getItemSize();
      String itemHeight = inputTicket.getItemHeight();
      String itemShape = inputTicket.getItemShape();
      
      String query = generateInsertString(ticketID, ticketType, itemColor, itemSize, itemHeight, itemShape);

      super.results = statement.executeQuery(query);
      
    }

    catch (SQLException e){

      super.printError(e);

    }

    finally {
      
      super.closeOpenClasses();

      return ticketResult;

    }
  }
}
