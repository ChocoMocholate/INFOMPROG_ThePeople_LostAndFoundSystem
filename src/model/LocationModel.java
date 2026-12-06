//package moodel;

public class LocationModel{

  private String locationID;
  private Building buildingName;

  public LocationModel() {
    
  }

  public LocationModel (String locationID, Building buildingName) {

    this.locationID = locationID;

    this.buildingName = buildingName;

  }

  public void setBuildingName(Building buildingName) {

    this.buildingName = buildingName;
    
  }

  public String getLocationID() {

    return locationID;

  }

  public Building buildingName() {

    return buildingName;

  }


}
