public abstract class LocationModel{

  private int locationID;
  private String buildingName;

  LocationModel (int locationID, String buildingName) {

    this.locationID = locationID;

    this.buildingName = buildingName;

  }

  public void setBuildingName(String buildingName) {

    this.buildingName = buildingName;
    
  }

  public int getLocationID() {

    return locationID;

  }

  public String buildingName() {

    return buildingName;

  }

}
