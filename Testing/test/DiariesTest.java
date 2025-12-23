import org.junit.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class DiariesTest {
    private Diaries diaries;

    @BeforeEach
    public void setUp() {
        diaries = new Diaries();
    }

    @Test
    public void testThatICanAddDiary() {
        diaries.addDiary("Live or keep living for others", "Jumanji");
        assertEquals(1, diaries.isEmpty());
    }

    @Test
    public void testThatICanFindDiaryByUserName() {
        diaries.addDiary("Lakiki", "2222");
        Diary diary = diaries.findByUserName("Lakiki");
        assertNotNull(diary);
        assertEquals("Lakiki",diary.getUsername());
    }

    @Test
    public void testThatICanDeleteFromDaries() {
        diaries.addDiary("Lakiki", "2222");
        diaries.deleteDiary("Lakiki","2222");
        assertEquals(0, diaries.isEmpty());
    }

}
