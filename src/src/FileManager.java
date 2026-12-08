import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.io.FileReader;
import java.util.Scanner;

public class FileManager {
  public static boolean saveEntryAsFile(DiaryEntry entry){
    int year = entry.getYear();
    int month = entry.getMonth();
    int day = entry.getDay();

    File dataDir = new File("data");
    if(!dataDir.exists() && !dataDir.mkdir()) return false;

    // 연도별 폴더 생성 (추가)
    File yearDir = new File("data/" + year);
    if(!yearDir.exists() && !yearDir.mkdir()) return false;

    String fileName = "";
    if(month < 10) fileName += "0";
    fileName += month + "-";
    if(day < 10) fileName += "0";
    fileName += day + ".txt";

    File file = new File("data/" + year + "/" + fileName);

    try{
      FileWriter writer = new FileWriter(file);

      writer.write(year + "\n");
      writer.write(month + "\n");
      writer.write(day + "\n");

      writer.write(entry.getTitle() + "\n");
      writer.write(entry.getMood() + "\n");

      ArrayList<String> tags = entry.getTags();

      if(tags == null){
        writer.write("0\n");
      }
      else{
        writer.write(tags.size() + "\n");

        for(int i=0; i<tags.size(); i++){
          writer.write(tags.get(i) + "\n");
        }
      }

      writer.write(entry.getContent());

      writer.close();
      return true;
    }
    catch(IOException e){
      System.out.println("파일 저장 오류: " + e.getMessage());
      return false;
    }
  }
  public static boolean deleteEntryFile(DiaryEntry entry){
    int year = entry.getYear();
    int month = entry.getMonth();
    int day = entry.getDay();

    String fileName = "";
    if(month < 10) fileName += "0";
    fileName += month + "-";
    if(day < 10) fileName += "0";
    fileName += day + ".txt";

    File file = new File("data/" + year + "/" + fileName);

    if(!file.exists()) return false;
    return file.delete();
  }

  
  public static DiaryEntry loadEntryFromFile(File file){
    Scanner reader = null;

    try{
      reader = new Scanner(new FileReader(file));

      String[] header = new String[6];

      for(int i=0; i<6; i++){
        if(!reader.hasNextLine()) return null;
        header[i] = reader.nextLine();
      }

      int year = Integer.parseInt(header[0]);
      int month = Integer.parseInt(header[1]);
      int day = Integer.parseInt(header[2]);
      String title = header[3];
      int mood = Integer.parseInt(header[4]);
      int tagCount = Integer.parseInt(header[5]);

      if(tagCount < 0) return null;

      ArrayList<String> tags = new ArrayList<String>();

      for(int i=0; i<tagCount; i++){
        if(!reader.hasNextLine()) return null;
        tags.add(reader.nextLine());
      }

      String content = "";
      boolean firstLine = true;

      while(reader.hasNextLine()){
        if(!firstLine) content += "\n";
        content += reader.nextLine();
        firstLine = false;
      }

      DiaryEntry entry = new DiaryEntry(year, month, day);

      entry.setTitle(title);
      entry.setContent(content);
      entry.setMood(mood);
      entry.setTags(tags);

      return entry;
    }
    catch(IOException e){
      System.out.println("파일 읽기 오류: " + file.getName());
      return null;
    }
    catch(NumberFormatException e){
      System.out.println("파일 내용 오류: " + file.getName());
      return null;
    }
    finally{
      if(reader != null) reader.close();
    }
  }

  public static ArrayList<DiaryEntry> loadAllEntries(){
    ArrayList<DiaryEntry> result = new ArrayList<DiaryEntry>();

    File dataDir = new File("data");
    File[] yearDirs = dataDir.listFiles();

    if(yearDirs == null) return result;

    for(int i=0; i<yearDirs.length; i++){
      if(!yearDirs[i].isDirectory()) continue;

      File[] files = yearDirs[i].listFiles();
      if(files == null) continue;

      for(int j=0; j<files.length; j++){
        if(!files[j].isFile()) continue;
        if(!files[j].getName().endsWith(".txt")) continue;

        DiaryEntry entry = loadEntryFromFile(files[j]);

        if(entry != null) result.add(entry);
      }
    }
    return result;
  }

}
