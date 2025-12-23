import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



public class DiaryTest {

    private Diary diary = new Diary("kiki","2222");
    //private Entry entry = new Entry(5,"Still","Dive High");

    @BeforeEach
    public void setUp(){
        diary = new Diary("kiki","2222");


    }
    @Test
    public void testDiaryIsEmty(){
        assertEquals(0,diary.isEmpty());

    }
    @Test
    public void testThatIfCanUnlockDiary(){
        assertEquals(diary.isLock("2222"), false);
    }

    @Test
    public void testThatICanCreateEntry() {
        assertFalse(diary.isLock("2222"));
        diary.createEntry(5, "Beleive", "I wish tomorrow exist");
        assertEquals(1,diary.isEmpty());
    }

    @Test
    public void testThatICanDeleteEntry() {
        diary.createEntry(5, "Beleive", "I wish tomorrow exist");
        diary.deleteEntry(5);
        assertEquals(0,diary.isEmpty());
    }
    @Test
    public void testThatIfICanUpdateEntry() {
        diary.unlockDiary("2222");
        diary.createEntry(5, "Beleiv", "I wish tomorrow exis");
        diary.updateEntry(5, "Beleive", "I wish tomorrow exist");
        Entry entry = diary.getEntryById(5);
        assertEquals("I wish tomorrow exist",entry.getBody());
        assertEquals("Beleive",entry.getTitle());
    }

    @Test
    public void testThatIfICanConfirmUsername() {
        assertEquals("kiki",diary.getUsername());
    }


}
