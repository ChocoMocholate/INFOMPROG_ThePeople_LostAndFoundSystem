package model;

public class Class {

  private String weekday;
  private String course;

  Class(String weekday, String course, int day, String sessionID, Location location, int startTime, int endTime) {

    super(sessionID, location, startTime, endTime);

    this.weekday = weekday;
    this.course = course;

  }

  public void setWeekday(String weekday) {

    this.weekday = weekday;

  }
  public void setCourse(String course) {

    this.course = course;

  }
  public String getWeekday() {

    return weekday;

  }
  public String getCourse() {

    return course;
  }
}
