package model;

public class Classroom extends LocationModel {

  private String roomNumber;

  public Classroom (String roomNumber, String locationID, Building buildingName){

    super (locationID, buildingName);

    this.roomNumber = roomNumber;
  }

  public String getRoomNumber() {

    return roomNumber;

  }
}
