public class LocationDataAccess extends DatabaseAccess{

  private generateQueryString(String locationID, String targetTable){

    return "SELECT * FROM location INNER JOIN "+ targetTable +" ON " ++"location.location_id = " + targetTable + ".location_id WHERE location_id =" + locationID;
  }

  public ItemModel getLocationData(String locationID){

    try{
      
      ItemModel resultLocation = null;

      String targetTable = checkTypeOfLocation(locationID);

      super.connectToDatabase();
      super.statement = super.connection.createStatement();

      String query = generateQueryString(locationID, targetTable);

      super.results = super.statement.executeQuery(query);

      while(super.results.next()){
        
        String locationID = results.getString("location_id");
        Building buildingName = Building.valueOf(results.getString("location_id"));

        if(targetTable.equals("public_space")){

          String nameOfSpace = results.getString("name");
          resultLocation = new PublicSpace(nameOfSpace, locationID, buildingName)

        }

        else if(targetTable.equals("classroom")){
          
          int nameOfSpace = results.getInt("room_number");
          resultLocation = new Classroom(room_number, locationID, buildingName);
          
        }

        else 

          throw new Exception("unidentifiable location");
        

      }
    }

    catch(SQLTimedOutException){

    }

    catch (SQLException e) {
      super.printError(e);
    }

    finally {
      super.closeAllOpenClasses();

      return resultLocation;
    }

  }

  private String checkTypeOfLocation(String locationID){

    try{
      
      String result = "";

      super.connectToDatabase();
      super.statement = super.connection.createStatement();
      super.results = super.statement.executeQuery("SELECT location_id FROM public_space WHERE location_id =" + locationID);

      while(super.results.next()){

        if (locationID.equals(results.getString("location_id")));
          result = "public_space";

        else 
          result = "classroom";
      }
    }

    catch (SQLException e) {
      super.printError(e);
    }

    finally {
      super.closeAllOpenClasses();

      return result;
    }
  }
}
