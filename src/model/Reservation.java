public class Reservation extends SessionModel {

  private String eventName;
  private String month;
  private int day;


  Reservation(String eventName, String month, int day, String sessionID, Location location, int startTime, int endTime) {

    super(sessionID, location, startTime, endTime);

    this.eventName = eventName;
    this.month = month;
    this.day = day;

  }

  public void setEventName(String eventName) {

    this.eventName = eventName;

  }

  public void setMonth(String month) {

    this.month = month;

  }

  public void setDay(int day) {

    this.day = day

  }

  public String getEventName() {

    return eventName;

  }

  public String getMonth() {

    return month;

  }

  public int getDay() {

    return day;
    
  }


}
