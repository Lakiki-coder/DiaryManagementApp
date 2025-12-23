import org.junit.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class EntryTest {

    private Entry entry;

    @BeforeEach
    public void setUp() {
        Entry entry ;
    }
    @Test
    public void testThatEntryIsEmpty(){
        assertTrue(entry.isEmpty());
    }

}
