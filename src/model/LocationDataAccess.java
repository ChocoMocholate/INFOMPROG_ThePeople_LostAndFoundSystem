package model;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.SQLTimeoutException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.time.LocalDate;

public class LocationDataAccess extends DatabaseAccess{

  private String generateQueryString(String locationID, String targetTable){

    return "SELECT * FROM location INNER JOIN "+ targetTable +" ON " + "location.location_id = " + targetTable + ".location_id WHERE location_id =" + locationID;
  }

  public LocationModel getLocationData(String locationID){

      LocationModel resultLocation = null;
    try{
      

      String targetTable = checkTypeOfLocation(locationID);

      super.connectToDatabase();
      super.statement = super.connection.createStatement();

      String query = generateQueryString(locationID, targetTable);

      super.results = super.statement.executeQuery(query);

      while(super.results.next()){
        
        locationID = results.getString("location_id");
        Building buildingName = Building.valueOf(results.getString("location_id"));

        if(targetTable.equals("public_space")){

          String nameOfSpace = results.getString("name");
          resultLocation = new PublicSpace(nameOfSpace, locationID, buildingName);

        }

        else if(targetTable.equals("classroom")){
          
          String room_number = results.getString("room_number");
          resultLocation = new Classroom(room_number, locationID, buildingName);
          
        }

        else {
          throw new Exception("unidentifiable location");
        }
      }
    }
    catch(SQLTimeoutException e){
      

    }

    catch (SQLException e) {
      super.printError(e);
    }
    catch (Exception e) {
      
    }
    finally {
      super.closeOpenClasses();
    }

      return resultLocation;

  }

  private String checkTypeOfLocation(String locationID){

    String result = "";
    try{
      

      super.connectToDatabase();
      super.statement = super.connection.createStatement();
      super.results = super.statement.executeQuery("SELECT location_id FROM public_space WHERE location_id =" + locationID);

      while(super.results.next()){

        if (locationID.equals(results.getString("location_id")))
          result = "public_space";

        else 
          result = "classroom";
      }
    }

    catch (SQLException e) {
      super.printError(e);
    }

    finally {
      super.closeOpenClasses();
    }

      return result;
  }
}
