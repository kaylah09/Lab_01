
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {

    @Test
    void constructor_and_getters() {
        Person p = new Person("903049", "Lilly", "Bullock", "Ms.", 1999);
        assertEquals("903049", p.getID());
        assertEquals("Lilly", p.getFirstName());
        assertEquals("Bullock", p.getLastName());
        assertEquals("Ms.", p.getTitle());
        assertEquals(1999, p.getYOB());
    }

    @Test
    void setters_and_validations() {
        Person p = new Person("111111", "A", "B", "", 2000);
        p.setFirstName("Bilbo");
        p.setLastName("Baggins");
        p.setTitle("Mr.");
        p.setYOB(1960);
        assertEquals("Bilbo", p.getFirstName());
        assertEquals("Baggins", p.getLastName());
        assertEquals("Mr.", p.getTitle());
        assertEquals(1960, p.getYOB());
        assertThrows(IllegalArgumentException.class, () -> p.setYOB(1939));
        assertThrows(IllegalArgumentException.class, () -> p.setYOB(2011));
    }

    @Test
    void special_methods_and_formats() {
        Person p = new Person("222222", "Bilbo", "Baggins", "Mr.", 1960);
        assertEquals("Bilbo Baggins", p.fullName());
        assertEquals("Mr. Bilbo Baggins", p.formalName());
        assertEquals("65", p.getAge(2025));
        assertEquals("222222, Bilbo, Baggins, Mr., 1960", p.toCSV());
        assertEquals("{\"ID\":\"222222\",\"firstName\":\"Bilbo\",\"lastName\":\"Baggins\",\"title\":\"Mr.\",\"YOB\":1960}", p.toJSON());
        assertEquals("<Person><ID>222222</ID><firstName>Bilbo</firstName><lastName>Baggins</lastName><title>Mr.</title><YOB>1960</YOB></Person>", p.toXML());
    }

    @Test
    void equals_works() {
        Person a = new Person("333333", "Jane", "Doe", "Ms.", 1990);
        Person b = new Person("333333", "Jane", "Doe", "Ms.", 1990);
        Person c = new Person("333333", "Janet", "Doe", "Ms.", 1990);
        assertTrue(a.equals(b));
        assertFalse(a.equals(c));
    }
}
