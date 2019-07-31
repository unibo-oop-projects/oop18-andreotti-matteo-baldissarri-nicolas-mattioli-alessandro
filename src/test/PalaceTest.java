package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import model.palace.Window;
import model.palace.Window.StatusOfWindow;
import model.palace.WindowImpl;

/**
 * Test the Palace.
 */
public class PalaceTest {

    /**
     * Test window's change status.
     */
    @org.junit.Test
    public void testWindowStatus() {
        final Window window = new WindowImpl(null);
        assertEquals(window.getStatus(), StatusOfWindow.OPEN);
        window.changeStatus();
        assertEquals(window.getStatus(), StatusOfWindow.PARTIAL_CLOSE);
        window.changeStatus();
        assertEquals(window.getStatus(), StatusOfWindow.CLOSE);
        window.changeStatus();
        assertEquals(window.getStatus(), StatusOfWindow.OPEN);
    }

}
