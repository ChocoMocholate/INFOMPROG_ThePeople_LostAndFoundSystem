package model;

public class PublicSpace extends LocationModel{

    private String nameOfSpace;

    public PublicSpace(String nameOfSpace, String locationID, Building buildingName) {
      
      super(locationID, buildingName);

      this.nameOfSpace = nameOfSpace;
    }

    public String getSpaceName() {
      return nameOfSpace;
    }

}
