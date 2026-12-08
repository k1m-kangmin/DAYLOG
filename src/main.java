
import java.util.Scanner;
import java.util.ArrayList;

public class main {
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    DiaryManager manager = new DiaryManager();

    while(true){
      System.out.println("\n===== DAYLOG =====");
      System.out.println("0 >> 종료");
      System.out.println("1 >> 일기 작성");
      System.out.println("2 >> 일기 조회");
      System.out.println("3 >> 일기 수정");
      System.out.println("4 >> 일기 삭제");
      System.out.println("5 >> 태그 검색");
      System.out.print("\n메뉴 선택 : ");

      int cmd = scanner.nextInt();
      scanner.nextLine();

      if(cmd == 0) break;

      int year = 0, month = 0, day = 0;

      if(cmd >= 1 && cmd <= 4){
        System.out.print("연도(0000): ");
        year = scanner.nextInt();
        System.out.print("월(00): ");
        month = scanner.nextInt();
        System.out.print("일(00): ");
        day = scanner.nextInt();
        scanner.nextLine();
      }

      if(cmd == 1){
        DiaryEntry entry = new DiaryEntry(year, month, day);

        System.out.print("제목: ");
        entry.setTitle(scanner.nextLine());

        System.out.print("내용: ");
        entry.setContent(scanner.nextLine());

        System.out.print("감정 점수(1~5): ");
        entry.setMood(scanner.nextInt());

        ArrayList<String> tags = new ArrayList<String>();

        System.out.println("태그를 입력하세요. (Enter로 종료)");

        scanner.nextLine();

        while(true){
          System.out.print("태그: ");
          String tag = scanner.nextLine();

          if(tag.equals("")) break;
          if(!tags.contains(tag)) tags.add(tag);
        }

        entry.setTags(tags);

        if(manager.addEntry(entry))
          System.out.println("일기가 등록되었습니다.");
        else
          System.out.println("일기 등록에 실패했습니다.");
      }

      else if(cmd == 2){
        DiaryEntry found = manager.getEntry(year, month, day);

        if(found == null){
          System.out.println("해당 날짜에 일기가 존재하지 않습니다.");
        }else{
          System.out.println("\n제목 : " + found.getTitle());
          System.out.println("내용 : " + found.getContent());
          System.out.println("감정 : " + found.getMood());
          System.out.println("태그 : " + found.getTags());
        }
      }

      else if(cmd == 3){
        DiaryEntry found = manager.getEntry(year, month, day);

        if(found == null){
          System.out.println("해당 날짜에 일기가 존재하지 않습니다.");
        }else{
          while(true){
            System.out.println("\n===== 일기수정 =====");
            System.out.println("0 >> 수정 종료");
            System.out.println("1 >> 제목");
            System.out.println("2 >> 내용");
            System.out.println("3 >> 감정");
            System.out.println("4 >> 태그");
            System.out.print("\n수정할 항목을 선택하세요 : ");

            int editCMD = scanner.nextInt();
            scanner.nextLine();

            if(editCMD == 0) break;

            else if(editCMD == 1){
              System.out.println("기존 제목 : " + found.getTitle());
              System.out.print("수정할 제목을 입력하세요 : ");
              found.setTitle(scanner.nextLine());
            }

            else if(editCMD == 2){
              System.out.println("기존 내용 : " + found.getContent());
              System.out.print("수정할 내용을 입력하세요 : ");
              found.setContent(scanner.nextLine());
            }

            else if(editCMD == 3){
              System.out.println("기존 감정 : " + found.getMood());
              System.out.print("수정할 감정을 입력하세요 : ");
              found.setMood(scanner.nextInt());
              scanner.nextLine();
            }

            else if(editCMD == 4){
              System.out.println("기존 태그 : " + found.getTags());
              System.out.println("수정할 태그를 입력하세요 : ");

              ArrayList<String> tags = new ArrayList<String>();

              while(true){
                System.out.print("태그: ");
                String tag = scanner.nextLine();

                if(tag.equals("")) break;
                if(!tags.contains(tag)) tags.add(tag);
              }

              found.setTags(tags);
            }

            else{
              System.out.println("잘못된 메뉴입니다.");
            }
          }

          if(FileManager.saveEntryAsFile(found))
            System.out.println("수정된 일기가 저장되었습니다.");
          else
            System.out.println("파일 저장에 실패했습니다.");
        }
      }

      else if(cmd == 4){
        if(manager.removeEntry(year, month, day)){
          System.out.println("일기가 삭제되었습니다.");
        }else{
          System.out.println("일기 삭제에 실패했습니다.");
        }
      }

      else if(cmd == 5){
        System.out.print("검색할 태그 : ");
        String tag = scanner.nextLine();

        ArrayList<DiaryEntry> result = manager.searchByTag(tag);

        if(result.size() == 0){
          System.out.println("검색 결과가 없습니다.");
        }else{
          System.out.println("\n===== 검색 결과 (" + result.size() + "건) =====");

          for(int i=0; i<result.size(); i++){
            DiaryEntry entry = result.get(i);

            System.out.println("\n날짜 : " + entry.getYear() + "-" +
                               entry.getMonth() + "-" + entry.getDay());
            System.out.println("제목 : " + entry.getTitle());
            System.out.println("내용 : " + entry.getContent());
            System.out.println("감정 : " + entry.getMood());
            System.out.println("태그 : " + entry.getTags());
          }
        }
      }

      else{
        System.out.println("잘못된 메뉴입니다.");
      }

      System.out.print("\nEnter를 눌러 메뉴 화면으로");
      scanner.nextLine();
    }

    scanner.close();
  }
}
