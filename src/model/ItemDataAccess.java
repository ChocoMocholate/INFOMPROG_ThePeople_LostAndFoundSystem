package model;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.sql.SQLException;
import java.sql.Connection;

public class ItemDataAccess extends DatabaseAccess {
    // FOR INSERTING ITEM
    

  private static String formatNumItem(int n){
    
    String stringNum = Integer.toString(n);
    
    if (n < 10)
      return "000" + stringNum;

    if (n >= 10 && n < 100)
      return "00" + stringNum;

    if (n >= 100 && n < 1000)
      return "0" + stringNum;

    return stringNum;
  }

  private String generateDate(){
    
    LocalDate dateToday= LocalDate.now(); 

    String stringDate = dateToday.toString();

    return stringDate;

  }

  private String generateID(){

    return nItemOfTheDay() + generateDate();
  }

  @SuppressWarnings("unused")
    private String generateInsertString(String itemID, String date, ItemType ticketType, String itemColor, String itemSize, String itemHeight, String itemShape){
        return "INSERT INTO item values(\'" + itemID + "\', \'" + date + "\', \'FALSE\', \'"  + ticketType.name() +  "\', \'" + itemColor + "\', \'" + itemSize + "\', \'" + itemHeight + "\', \'" + itemShape + "\')";
    }

    // FOR INSERTING ITEM_OWNER
    @SuppressWarnings("unused")
    private String generateInsertString(String itemID, String userID) {
        return "INSERT INTO item_owner VALUES(\'" + itemID + "\', 'NULL', \'" + userID + "\')";
    }

    // FOR INSERTING ITEM_LOCATION
    @SuppressWarnings("unused")
    private String generateInsertString(String itemID, int locationID) {
        return "INSERT INTO item_location VALUES(\'" + itemID + "\', 'NULL', \'" + Integer.toString(locationID) + "\')";
    }


    // FOR DISPLAYING THE LIST OF ITEMS
    public ArrayList<ItemModel> itemList() {
        ArrayList<ItemModel> items = new ArrayList<>();

        try {
            super.connectToDatabase();
            super.statement = super.connection.createStatement();
            super.results = statement.executeQuery("SELECT * FROM item" );

            while (results.next()) {
                String itemID = results.getString("item_id");
                String itemDate = results.getString("item_id").substring(4); // DATE TYPE
                String itemName = results.getString("item_name");
                ItemType itemType = ItemType.valueOf(results.getString("item_type"));
                String itemColor = results.getString("item_color");
                String itemSize = results.getString("item_size");
                String itemHeight = results.getString("item_height");
                String itemShape = results.getString("item_shape");
                String itemDescription = results.getString("item_description");

                // TODO: MODIFY ITEMMODEL TO CONTAIN LOCALDATE FOR ITEMDATE
                items.add(new ItemModel(itemID, itemDate, itemName, itemType, itemColor, itemSize, itemHeight, itemShape, itemDescription));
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


    //implement to check if pang ilan item of the day is the new item
    // INSERT A NEW ITEM
    public void inputNewItem(ItemModel inputItem){

        try {
            super.connectToDatabase();
            super.statement = super.connection.createStatement();

            String itemID = generateID();
            String submissionDate = inputItem.getDate();
            ItemType itemType = inputItem.getItemType();
            String itemColor = inputItem.getItemColor();
            String itemSize = inputItem.getItemSize();
            String itemHeight = inputItem.getItemHeight();
            String itemShape = inputItem.getItemShape();
            
            int locationID = inputItem.getLocation().getLocationID();
            
            String query = generateInsertString(itemID, submissionDate, itemType, itemColor, itemSize, itemHeight, itemShape);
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
    private boolean insertIntoSubmittedItem(String itemID, int locationID) {
        boolean returnResult = false;   

        try {     

            super.connectToDatabase();
            super.statement = super.connection.createStatement();

            String query = generateInsertString(itemID, locationID);
            int result = super.statement.executeUpdate(query);

            if (result > 0) {
                return_result = true;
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
              
              nItem = Integer.parseInt(itemID.substring(0,4))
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
}
