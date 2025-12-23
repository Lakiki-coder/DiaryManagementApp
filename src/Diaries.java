import java.util.ArrayList;
import java.util.List;

public class Diaries {

    private List<Diary> diaries = new ArrayList<>();

    public void addDiary(String title, String body) {
        if (diaries.contains(new Diary(title, body))) {
            throw new IllegalArgumentException("Diary already exists");
        } else diaries.add(new Diary(title, body));

    }
    public Diary findByUserName(String userName) {
        for (Diary diary : diaries) {
            if(userName.equals(diary.getUsername())) {
                return diary;
            }
        }
        throw new InvalidDiaryException("Username not found");
    }

    public void deleteDiary(String username, String password) {
        Diary toDelete = null;
        for (Diary diary : diaries) {
            if (diary.getUsername().equals(username) ) {
                toDelete = diary;
                break;
            }
        }
        if (toDelete != null) diaries.remove(toDelete);
    }
    public int isEmpty() {
        return diaries.size();
    }
}
