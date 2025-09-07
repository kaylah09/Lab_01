import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    @Test
    void constructor_and_getters() {
        Product p = new Product("123456", "Notebook", "College ruled", 2.49);
        assertEquals("123456", p.getID());
        assertEquals("Notebook", p.getName());
        assertEquals("College ruled", p.getDescription());
        assertEquals(2.49, p.getCost(), 0.0001);
    }

    @Test
    void setters_and_validations() {
        Product p = new Product("222222", "Pencil", "HB", 0.7);
        p.setName("Pen");
        p.setDescription("Blue ink");
        p.setCost(1.25);
        assertEquals("Pen", p.getName());
        assertEquals("Blue ink", p.getDescription());
        assertEquals(1.25, p.getCost(), 0.0001);
        assertThrows(IllegalArgumentException.class, () -> p.setCost(-1.0));
    }

    @Test
    void formats_and_equals() {
        Product a = new Product("999999", "Paper", "A4", 3.0);
        assertEquals("999999, Paper, A4, 3.00", a.toCSV());
        assertEquals("{\"ID\":\"999999\",\"name\":\"Paper\",\"description\":\"A4\",\"cost\":3.00}", a.toJSON());
        assertEquals("<Product><ID>999999</ID><name>Paper</name><description>A4</description><cost>3.00</cost></Product>", a.toXML());
        Product b = new Product("999999", "Paper", "A4", 3.0);
        Product c = new Product("999999", "Paper", "A4-Heavy", 3.0);
        assertTrue(a.equals(b));
        assertFalse(a.equals(c));
    }
}
