package object;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author nathanomana
 *         Unit tests for ObjectMaker.
 *
 *         Tests factory object generation paths based on index cases.
 */
public class ObjectMakerUnitTest {

    @Test
    public void testCreateObject_Wheat() {
        SuperObject obj = ObjectMaker.createObject(1);
        assertNotNull(obj);
        assertTrue(obj instanceof OBJ_Wheat);
    }

    @Test
    public void testCreateObject_Pig() {
        SuperObject obj = ObjectMaker.createObject(2);
        assertNotNull(obj);
        assertTrue(obj instanceof OBJ_Pig);
    }

    @Test
    public void testCreateObject_Barnhouse() {
        SuperObject obj = ObjectMaker.createObject(3);
        assertNotNull(obj);
        assertTrue(obj instanceof OBJ_Barnhouse);
    }

    @Test
    public void testCreateObject_Trap() {
        SuperObject obj = ObjectMaker.createObject(4);
        assertNotNull(obj);
        assertTrue(obj instanceof OBJ_Trap);
    }

    @Test
    public void testCreateObject_Null() {
        SuperObject obj0 = ObjectMaker.createObject(0);
        assertNull(obj0);

        SuperObject obj5 = ObjectMaker.createObject(5);
        assertNull(obj5);
    }
}
