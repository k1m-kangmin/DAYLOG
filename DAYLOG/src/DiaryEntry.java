import java.util.ArrayList;

public class DiaryEntry {
  private int year;
  private int month;
  private int day;
  private String title;
  private String content;
  private int mood;
  private ArrayList<String> tags;

  public DiaryEntry(int year, int month, int day){
    this.year = year;
    this.month = month;
    this.day = day;
  }
  
  public void setTitle(String title){
    this.title = title;
  }

  public void setContent(String content){
    this.content = content;
  }

  public void setMood(int mood){
    this.mood = mood;
  }

  public void setTags(ArrayList<String> tags){
    this.tags = tags;
  }

  public int getYear() {
    return year;
  }

  public int getMonth() {
    return month;
  }

  public int getDay() {
    return day;
  }

  public String getTitle() {
    return title;
  }

  public String getContent() {
    return content;
  }

  public int getMood() {
    return mood;
  }

  public ArrayList<String> getTags() {
    return tags;
  }

}
