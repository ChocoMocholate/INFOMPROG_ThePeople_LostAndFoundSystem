import java.time.LocalDate;
import java.util.ArrayList;

public class AnnouncementModel {

  private final String header = "---Ticket Announcement---";
  String body;
  String date;

  public AnnouncementModel() {
    
  }

  public AnnouncementModel(String contents) {

    this.contents;
    this.date = generateDate();

  }

  public setBody(String body){
    this.body = body;
  }
  public getBody(){

    return contents;
  }

  private String generateDate(){

    LocalDate dateToday= LocalDate.now(); // Create a date object

    String stringDate = dateToday.toString();


    return stringDate;

  }

  public String printAnnouncement() {

      ArrayList<String> announcementContents = new ArrayList<>();

      announcementContents.add(header);
      announcementContents.add(date);
      announcementContents.add(body);

      return announcementContents;
  }
}
