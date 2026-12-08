import java.util.ArrayList;
import java.util.HashMap;

public class DiaryManager {
  private HashMap<String, DiaryEntry> entries;

  public DiaryManager(){
    entries = new HashMap<String, DiaryEntry>();

    ArrayList<DiaryEntry> saved = FileManager.loadAllEntries();

    for(int i=0; i<saved.size(); i++){
      DiaryEntry entry = saved.get(i);

      String key = entry.getYear() + "-" +
                   entry.getMonth() + "-" +
                   entry.getDay();

      entries.put(key, entry);
    }
  }

  public boolean addEntry(DiaryEntry entry){
    String key = entry.getYear() + "-" +
                 entry.getMonth() + "-" +
                 entry.getDay();

    if(entries.containsKey(key)) return false;
    if(!FileManager.saveEntryAsFile(entry)) return false;
    
    entries.put(key,entry);
    return true;
  }

  public boolean removeEntry(int year, int month, int day){
    String key = year + "-" + month + "-" + day;

    DiaryEntry entry = entries.get(key);

    if(entry == null) return false;
    if(!FileManager.deleteEntryFile(entry)) return false;

    entries.remove(key);
    return true;
  }

  public DiaryEntry getEntry(int year, int month, int day){
    String key = year + "-" + month + "-" + day;

    return entries.get(key);
  }

  public ArrayList<DiaryEntry> searchByTag(String tag){
    ArrayList<DiaryEntry> result = new ArrayList<DiaryEntry>();

    for(String key : entries.keySet()){
      DiaryEntry entry = entries.get(key);

      if(entry.getTags() != null && entry.getTags().contains(tag)) result.add(entry);
    }
    
    return result;
  }
}
