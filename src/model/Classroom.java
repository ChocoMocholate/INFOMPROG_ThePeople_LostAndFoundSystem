public class Classroom extends LocationModel {

  private int roomNumber;

  Classroom (int roomNumber, int locationID, String buildingName){

    super (locationID, buildingName);

    this.roomNumber = roomNumber;
  }

  public int getRoomNumber() {

    return roomNumber;

  }
}
