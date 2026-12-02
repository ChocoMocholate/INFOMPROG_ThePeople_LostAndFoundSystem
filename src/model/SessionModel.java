public class SessionModel {

  private String sessionID;
  private LocationModel location;
  private int startTime;
  private int endTime;

  SessionModel (String sessionID, Location location, int startTime, int endTime) {

    this.sessionID = sessionID;

    this.location = location;

    this.startTime = startTime;

    this.endTime = endTime;

  }

  public void setStartTime(int startTime){

    this.startTime = startTime;

  }

  public void setEndTime(int endTime){

    this.endTime = endTime;

  }
  
  public LocationModel getLocation(){

    return location;

  }

  public String getSessionID(){
  
    return sessionID;
  }

  public int getStartTime(){

    return startTime;

  }


  public int getEndTime(){

    return endTime;

  }
}
