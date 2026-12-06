public abstract class LocationModel{

  private int locationID;
  private Building buildingName;

  LocationModel (int locationID, Building buildingName) {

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

  public enum Building {
    MRR,
    EKR
  }

}
