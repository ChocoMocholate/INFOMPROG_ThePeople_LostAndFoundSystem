package model;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.sql.SQLException;
import java.sql.Connection;
import java.time.LocalDate;

public class ItemDataAccess extends DatabaseAccess implements DateGenerator {
    // FOR INSERTING ITEM
    
  private boolean intToBool(int bool){

    if (bool >= 1) 
        return true;
    
    else
        return false;
    
  }

  private String formatNumItem(int n){
    
    String stringNum = Integer.toString(n);
    
    if (n < 10)
      return "000" + stringNum;

    if (n >= 10 && n < 100)
      return "00" + stringNum;

    if (n >= 100 && n < 1000)
      return "0" + stringNum;

    return stringNum;
  }

  public String generateDate(){

    
    LocalDate dateToday= LocalDate.now(); 

    String stringDate = dateToday.toString();

    String[] splitDate = stringDate.split("-");

    return splitDate[0] + splitDate[1] + splitDate[2];

  }

  private String generateID(){

    return nItemOfTheDay() + generateDate();
  }

  @SuppressWarnings("unused")
    private String generateInsertString(String itemID, String date, String itemName, ItemType itemType, String itemColor, String itemSize, String itemHeight, String itemShape, String itemDescription, String providedName,String locationID){
        return "INSERT INTO item values(\'" + itemID + "\', \'" + date + "\', \'FALSE\', \'"  + itemName +  "\', \'" + itemType.name() +  "\', \'" + itemColor + "\', \'" + itemSize + "\', \'" + itemHeight + "\', \'" + itemShape + "\', \'" + itemDescription + "\', \'" + providedName + "\', \'" + locationID + "\')";
    }

    // FOR INSERTING ITEM_LOCATION
    @SuppressWarnings("unused")
    private String generateInsertString(String itemID, String locationID) {
        return "INSERT INTO item_location VALUES(\'" + itemID + "\', 'NULL', \'" + locationID + "\')";
    }


    // FOR DISPLAYING THE LIST OF ITEMS
    protected ArrayList<ItemModel> itemList() {
        ArrayList<ItemModel> items = new ArrayList<>();

        try {
            LocationDataAccess locationAccessPoint = new LocationDataAccess();
            super.connectToDatabase();
            super.statement = super.connection.createStatement();
            super.results = statement.executeQuery("SELECT * FROM item" );

            while (results.next()) {
                String itemID = results.getString("item_id");
                boolean isFound = intToBool(results.getInt("is_found"));
                String itemDate = results.getString("submission_date"); // DATE TYPE
                String itemName = results.getString("item_name");
                ItemType itemType = ItemType.valueOf(results.getString("item_type"));
                String itemColor = results.getString("item_color");
                String itemSize = results.getString("item_size");
                String itemHeight = results.getString("item_height");
                String itemShape = results.getString("item_shape");
                String itemDescription = results.getString("item_description");
                String locationID = results.getString("location_id");
                String providedName = results.getString("provided_name");
                
                LocationModel suggestedLocation = locationAccessPoint.getLocationData(locationID);

                items.add(new ItemModel(itemID, providedName, itemName, isFound, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, itemDate, suggestedLocation));
            }
        }
        catch (SQLException e){
            super.printError(e);
        }
        finally {
            super.closeOpenClasses();
        }

        return items;

    }


    // INSERT A NEW ITEM
    protected void inputNewItem(LostAndFoundEntity inputItem){

        try {
            super.connectToDatabase();
            super.statement = super.connection.createStatement();

            String itemID = generateID();
            String submissionDate = inputItem.getDate();
            String itemName = ((ItemModel)inputItem).getItemName();
            ItemType itemType = inputItem.getItemType();
            String itemColor = inputItem.getItemColor();
            String itemSize = inputItem.getItemSize();
            String itemHeight = inputItem.getItemHeight();
            String itemShape = inputItem.getItemShape();
            String itemDescription = inputItem.getItemDescription();
            String providedName = ((ItemModel)inputItem).getProvidedName();
            
            String locationID = inputItem.getLocation().getLocationID();

            String query = generateInsertString(itemID, submissionDate, itemName, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription, providedName,locationID);

            int result = super.statement.executeUpdate(query);
            
            boolean secondResult = insertIntoSubmittedItem(itemID, locationID);

            super.statement.executeUpdate("COMMIT");

            if (result > 0 && secondResult) {
                System.out.println("insertion success");
            }
            else {
                throw new Exception ("insertion unsuccessful");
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
    }


    // TODO: IMPLEMENT LOCATION INSERTION
    private boolean insertIntoSubmittedItem(String itemID, String locationID) {
        boolean returnResult = false;   

        try {     

            super.connectToDatabase();
            super.statement = super.connection.createStatement();

            String query = generateInsertString(itemID, locationID);
            int result = super.statement.executeUpdate(query);

            if (result > 0) {
                returnResult = true;
                System.out.println("update success!");
            }

            else {
                throw new Exception ("update unsuccessful");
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

        return returnResult;
    }
    
    private String nItemOfTheDay () {
      
      int nItem;
      String result = "";

        try {     
            super.connectToDatabase();
            super.statement = super.connection.createStatement();
            super.results = super.statement.executeQuery("SELECT MAX(item_id) AS max_item_id FROM item");

            while(results.next()){

              String itemID = results.getString("max_item_id");
              
              nItem = Integer.parseInt(itemID.substring(0,4));
              nItem ++;
              
              if (nItem > 9999)
                throw new Exception("max items for today reached");

              else 
                result = formatNumItem(nItem);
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

        return result;
    }

  protected boolean changeItemStatus (String itemID){

    try {
      

      super.connectToDatabase();
      super.statement = super.connection.createStatement();
      super.results = super.statement.executeQuery("SELECT item_id FROM item WHERE item_id =" + itemID);

      while(results.next()){

        if (itemID.equals(results.getString("item_id"))){
          
          boolean resultTwo = super.statement.execute("SET ticket UPDATE is_found = TRUE WHERE item_id =" + itemID);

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


  protected boolean changeItemStatus(String itemID, String is_found){

    try {
      super.connectToDatabase();
      super.statement = super.connection.createStatement();
      super.results = super.statement.executeQuery("SELECT item_id FROM item WHERE item_id =" + itemID);

      while(results.next()){

        if (itemID.equals(results.getString("item_id"))){
          
          boolean resultTwo = super.statement.execute("SET ticket UPDATE is_found = " + is_found + " WHERE item_id =" + itemID);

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
