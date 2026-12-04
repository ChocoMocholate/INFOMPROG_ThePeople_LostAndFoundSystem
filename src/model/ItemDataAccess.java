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
    private String generateInsertStringUser(String itemID, String userID) {
        return "INSERT INTO item_owner VALUES(\'" + itemID + "\', 'NULL', \'" + userID + "\')";
    }

    // FOR INSERTING ITEM_LOCATION
    @SuppressWarnings("unused")
    private String generateInsertStringLocation(String itemID, String locationID) {
        return "INSERT INTO item_location VALUES(\'" + itemID + "\', 'NULL', \'" + locationID + "\')";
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
                ItemType itemType = ItemType.valueOf(results.getString("item_type"));
                String itemColor = results.getString("item_color");
                String itemSize = results.getString("item_size");
                String itemHeight = results.getString("item_height");
                String itemShape = results.getString("item_shape");

                items.add(new ItemModel(itemID, itemDate, itemType, itemColor, itemSize, itemHeight, itemShape));
            }
        }

        catch (SQLException e){
            super.printError(e);
        }

        finally {
            super.closeOpenClasses();
            return items;
        }
    }



    // INSERT A NEW ITEM
    public void inputNewItem(LostAndFoundEntity inputItem){

        try {
            super.connectToDatabase();
            super.statement = super.connection.createStatement();

            inputItem.generateDate();

            String ticketID = ((ItemModel)inputItem).getItemID();
            String submissionDate = inputItem.getDate();
            ItemType ticketType = inputItem.getItemType();
            String itemColor = inputItem.getItemColor();
            String itemSize = inputItem.getItemSize();
            String itemHeight = inputItem.getItemHeight();
            String itemShape = inputItem.getItemShape();
            
            
            String query = generateInsertString(ticketID, submissionDate, ticketType, itemColor, itemSize, itemHeight, itemShape);
            int result = super.statement.executeUpdate(query);
            

            if (result > 0) {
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


}