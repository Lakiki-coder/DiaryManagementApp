import java.util.ArrayList;

public class Diary {
    private String username;
    private final String password ;
    private boolean isLocked;
    private ArrayList<Entry> entries = new ArrayList<>();

    public Diary(String username, String password) {
        this.password = password;
        this.username = username;
    }
    public int isEmpty() {
        return entries.size();
    }

    public String getUsername() {
        return username;
    }

    public void unlockDiary(String pass) {
       if( this.password.equals(pass)) {
           this.isLocked = false;
       }
    }

    public boolean isLock(String pass) {
        unlockDiary(pass);
        return isLocked;
    }
    public void createEntry(int id, String title, String body) {
        if (!isLocked) {
            Entry newEntry = new Entry(id, title, body);
            entries.add(newEntry);
        } else {
            throw new InvalidDiaryException("Diary is locked. Cannot create entry.");
        }
    }
    public Entry deleteEntry(int id)  {
            if (!isLocked) {
                for (Entry entry : entries) {
                    if (entry.getId() == id) {
                        entries.remove(entry);
                        return entry;
                    }
                }
            } else {
                throw new InvalidDiaryException("Diary is locked. Cannot delete entry.");
            }
            return null;
        }
    public void updateEntry(int id, String title, String body) {
        if (!isLocked) {
          for (Entry entry : entries) {
              if (entry.getId() == id) {
                  entry.setTitle(title);
                  entry.setBody(body);
              }
          }
      } else {
          throw new InvalidDiaryException("Diary is locked. Cannot update entry.");
      }
    }


    public Entry getEntryById(int id) {
        if (!isLocked) {
            for (Entry entry : entries) if (entry.getId() == id) return entry;
        }
        throw new InvalidDiaryException("Diary is locked. Cannot get entry.");
    }
}
