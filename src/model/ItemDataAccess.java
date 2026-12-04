package model;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.sql.SQLException;
import java.sql.Connection;

public class ItemDataAccess extends DatabaseAccess {
    // FOR INSERTING ITEM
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
                String itemID = results.getString("item_id").substring(0, 3);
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



    // INSERT A NEW ITEM
    public void inputNewItem(ItemModel inputItem, LocationModel location){

        try {
            super.connectToDatabase();
            super.statement = super.connection.createStatement();

            // inputItem.generateDate();

            String itemID = inputItem.getItemID();
            String submissionDate = inputItem.getDate();
            ItemType itemType = inputItem.getItemType();
            String itemColor = inputItem.getItemColor();
            String itemSize = inputItem.getItemSize();
            String itemHeight = inputItem.getItemHeight();
            String itemShape = inputItem.getItemShape();
            
            int locationID = inputItem.getFoundLocation().getLocationID();
            
            String query = generateInsertString(itemID, submissionDate, itemType, itemColor, itemSize, itemHeight, itemShape);
            int result = super.statement.executeUpdate(query);
            super.statement.executeUpdate("COMMIT");
            
            boolean secondResult = insertIntoSubmittedTicket(itemID, locationID);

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
    private boolean insertIntoSubmittedTicket(String itemID, int locationID) {
        boolean return_result = false;   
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

        return return_result;
    }

}