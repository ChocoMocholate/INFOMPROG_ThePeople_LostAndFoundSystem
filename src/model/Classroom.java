package model;

public class Classroom extends LocationModel {

  private int roomNumber;

  Classroom (int roomNumber, String locationID, Building buildingName){

    super (locationID, buildingName);

    this.roomNumber = roomNumber;
  }

  public int getRoomNumber() {

    return roomNumber;

  }
}
