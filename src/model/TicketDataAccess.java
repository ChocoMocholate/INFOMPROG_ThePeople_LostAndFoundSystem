package model;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.time.LocalDate;

public class TicketDataAccess extends DatabaseAccess implements DateGenerator{
 

  private boolean intToBool(int bool){

    if (bool >= 1) 
        return true;
    
    else
        return false;
    
  }
  private boolean insertIntoSubmittedTicket(String ticketID){

    boolean result = false;   

    try {     

      String userID = ticketID.substring(0, 8);

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      String query = generateInsertString(ticketID, userID);
      
      boolean resultUpdate = super.statement.execute(query);
      super.statement.execute("COMMIT");

      if (resultUpdate){
        result = true;
        System.out.println("update success!");
      }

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

    return result;
  }

  protected boolean insertIntoSubmittedTicket(String ticketID, String staffID){

    boolean result = false;   

    String userID = ""; 
    try {     


      super.connectToDatabase();
      super.statement = super.connection.createStatement();
      super.results = super.statement.executeQuery("SELECT user_id FROM submitted_tickets WHERE ticket_id = " + ticketID);

      while (results.next()){

        userID = results.getString("user_id");
      }
      String query = generateInsertString(ticketID, userID, staffID);

      boolean insert = super.statement.execute(query);
      super.statement.executeQuery("COMMIT");

      if (insert){
        result = true;

        System.out.println("update success!");
      }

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
    return result;
  }

  public String generateDate(){

    LocalDate dateToday= LocalDate.now(); 

    String stringDate = dateToday.toString();

    String[] splitDate = stringDate.split("-");

    return splitDate[0] + splitDate[1] + splitDate[2];

  }

  private String generateInsertString(String ticketID, String date, ItemType ticketType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, String locationID){

    return "INSERT INTO ticket values(\'" + ticketID + "\', \'" + date +  "\', \'DEFAULT\', \'"  + ticketType.name() +  "\', \'" + itemColor + "\', \'" + itemSize + "\', \'" + itemHeight + "\', \'" + itemShape +  "\', \'" + itemDescription + "\', \'" + locationID + "\')";

  }

  private String generateInsertString(String ticketID, String userID){

    return "INSERT INTO submitted_tickets VALUES(\'" + ticketID + "\', 'NULL', \'" + userID + "\')";

  }

  private String generateInsertString(String ticketID, String userID, String staffID){

    return "INSERT INTO submitted_tickets VALUES(\'" + ticketID + "\'," + staffID + " , \'" + userID + "\')";

  }

  private String generateUpdateString(String ticketID){

    return "UDPATE ticket SET is_resovled = 1 WHERE ticker_id =" + ticketID;

  }

  protected ArrayList<TicketModel> ticketList(){

    ArrayList<TicketModel> tickets = new ArrayList<>();
    LocationDataAccess locationAccessPoint = new LocationDataAccess();

    try{

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      super.results = statement.executeQuery("SELECT * FROM ticket");

      while (results.next()){

        String ticketID = results.getString("ticket_id");
        String submissionDate = results.getString("submission_date");
        boolean isResolved = intToBool(results.getInt("is_resolved"));
        ItemType ticketType = ItemType.valueOf(results.getString("ticket_type"));
        String itemColor = results.getString("item_color");
        String itemSize = results.getString("item_size");
        String itemHeight = results.getString("item_height");
        String itemShape = results.getString("item_shape");
        String itemDescription = results.getString("item_description");
        String locationID = results.getString("location_id");
        String userID = results.getString("user_id");
        
        LocationModel suggestedLocation = locationAccessPoint.getLocationData(locationID);

        tickets.add(new TicketModel(ticketID, isResolved, ticketType, itemColor, itemSize, itemHeight, itemShape, itemDescription, submissionDate, suggestedLocation, userID));
      }
    }

    catch (SQLException e){

      super.printError(e);

    }

    finally {
      
      super.closeOpenClasses();

    }

    return tickets;
  }

  protected ArrayList<TicketModel> userTicketData(String userID){

    ArrayList<TicketModel> ticketResult = new ArrayList<>();
    LocationDataAccess locationAccessPoint = new LocationDataAccess();

    try{

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      super.results = statement.executeQuery("SELECT * FROM ticket" );

      while (results.next()){

        String ticketID = results.getString("ticket_id");

        String resultID = ticketID.substring(0, 8);
        
        if (userID.equals(resultID)){
            
          String submissionDate = results.getString("submission_date");
          boolean isResolved = intToBool(results.getInt("is_resolved"));
          ItemType ticketType = ItemType.valueOf(results.getString("ticket_type"));
          String itemColor = results.getString("item_color");
          String itemSize = results.getString("item_size");
          String itemHeight = results.getString("item_height");
          String itemShape = results.getString("item_shape");
          String itemDescription = results.getString("item_description");
          String locationID = results.getString("location_id");
          
          LocationModel suggestedLocation = locationAccessPoint.getLocationData(locationID);

          ticketResult.add(new TicketModel(ticketID, isResolved, ticketType, itemColor, itemSize, itemHeight, itemShape, itemDescription, submissionDate, suggestedLocation, userID));
        }

      }
    }

    catch (SQLException e){

      super.printError(e);

    }

    finally {
      
      super.closeOpenClasses();

    }

    return ticketResult;

  }

  protected void inputNewTicket(LostAndFoundEntity inputTicket){

    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      inputTicket.generateDate();

      String ticketID = ((TicketModel)inputTicket).getTicketID();
      String submissionDate = inputTicket.getDate();
      ItemType ticketType = inputTicket.getItemType();
      String itemColor = inputTicket.getItemColor();
      String itemSize = inputTicket.getItemSize();
      String itemHeight = inputTicket.getItemHeight();
      String itemShape = inputTicket.getItemShape();
      String itemDescription = inputTicket.getItemDescription();
      LocationModel itemLocation = inputTicket.getLocation();

      String locationID = itemLocation.getLocationID();
      
      String query = generateInsertString(ticketID, submissionDate, ticketType, itemColor, itemSize, itemHeight, itemShape, itemDescription, locationID);
      
      int result = statement.executeUpdate(query);


      boolean resultSecond = insertIntoSubmittedTicket(ticketID);

      super.statement.execute("COMMIT");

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

  protected void updateTicketStatus(String ticketID){
    
    try {

      super.connectToDatabase();

      super.statement = super.connection.createStatement();

      String query = generateUpdateString(ticketID);

      int result = statement.executeUpdate(query);

      statement.execute("COMMIT");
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
  
  protected boolean isStaffInvolvedTicket(String ticketID, String accountID) {


    try {

      super.connectToDatabase();
      super.statement = super.connection.createStatement();
      super.results = super.statement.executeQuery("SELECT staff_id FROM submitted_tickets WHERE (staff_id = " + accountID + ") AND (ticker_id = " + ticketID);

      while(results.next()){
        if (ticketID.equals(results.getString("ticket_id")))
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

  protected boolean checkUserLimit(String userID) {

    try {
      
      String ticketIDQuery = userID + generateDate(); 

      super.connectToDatabase();
      super.statement = super.connection.createStatement();
      super.results = statement.executeQuery("SELECT ticket_id FROM submitted_tickets WHERE ticket_id =" + ticketIDQuery);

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

  protected boolean changeTicketStatus(String ticketID){

    try {
      

      super.connectToDatabase();
      super.statement = super.connection.createStatement();
      super.results = super.statement.executeQuery("SELECT ticket_id FROM ticket WHERE ticket_id =" + ticketID);

      while(results.next()){

        if (ticketID.equals(results.getString("ticket_id"))){
          
          boolean resultTwo = super.statement.execute("SET ticket UPDATE is_resolved = TRUE WHERE ticket_id =" + ticketID);

          if (resultTwo){
            System.out.println("update success!");

          }

          else 
            throw new Exception("update unsuccessful");

        }
      }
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

    return false;
  }

  protected boolean changeTicketStatus(String ticketID, String status){

    try {
      

      super.connectToDatabase();
      super.statement = super.connection.createStatement();
      super.results = super.statement.executeQuery("SELECT ticket_id FROM ticket WHERE ticket_id =" + ticketID);

      while(results.next()){

        if (ticketID.equals(results.getString("ticket_id"))){
          
          boolean resultTwo = super.statement.execute("SET ticket UPDATE is_resolved = " + status + " WHERE ticket_id =" + ticketID);

          if (resultTwo){
            System.out.println("update success!");

          }

          else 
            throw new Exception("update unsuccessful");

        }
      }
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

    return false;
  }
}
