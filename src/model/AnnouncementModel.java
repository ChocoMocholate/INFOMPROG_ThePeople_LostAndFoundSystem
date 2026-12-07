package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class AnnouncementModel {



  private final String header = "---Ticket Announcement---";
  String body;
  String date;

  public AnnouncementModel() {
    
  }

  public AnnouncementModel(String body) {

    this.body = body;
    this.date = generateDate();

  }

  public void setBody(String body){
    this.body = body;
  }
  public String getBody(){

    return body;
  }

  private String generateDate(){

    LocalDate dateToday= LocalDate.now(); // Create a date object

    String stringDate = dateToday.toString();


    return stringDate;

  }

  public ArrayList<String> printAnnouncement() {

      ArrayList<String> announcementContents = new ArrayList<>();

      announcementContents.add(header);
      announcementContents.add(date);
      announcementContents.add(body);

      return announcementContents;
  }
}
