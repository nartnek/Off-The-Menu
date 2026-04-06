package object;
import org.junit.Test;
import static org.junit.Assert.*;
import org.mockito.Mockito;

import core.GamePanel;

/**
 * @author nathanomana
 *         Unit tests for OBJ_Barnhouse.
 *
 *         Tests initialization attributes and interaction with GamePanel.
 */
public class OBJ_BarnhouseUnitTest {

    @Test
    public void testConstructor() {
        OBJ_Barnhouse barn = new OBJ_Barnhouse();
        
        assertEquals("Barnhouse", barn.name);
        assertNotNull(barn.image);
        assertNotNull(barn.closedBarn);
        assertNotNull(barn.openedBarn);
        assertFalse(barn.open);
    }

    @Test
    public void testUpdate() {
        OBJ_Barnhouse barn = new OBJ_Barnhouse();
        GamePanel mockGp = Mockito.mock(GamePanel.class);
        
        assertFalse(barn.open);
        
        barn.update(mockGp);
        
        assertTrue(barn.open);
        assertSame(barn.openedBarn, barn.image);
    }
}
