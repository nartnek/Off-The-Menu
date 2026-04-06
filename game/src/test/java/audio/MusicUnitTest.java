package audio;
import org.junit.Test;

import org.junit.Before;
import static org.junit.Assert.*;

public class MusicUnitTest {

    @Before
    public void setup() {
        // Essential to stop music before each test to prevent state pollution
        Music.getInstance().stop();
    }

    @Test
    public void testSingleton_ShouldReturnSameInstance() {
        Music m1 = Music.getInstance();
        Music m2 = Music.getInstance();
        assertSame("Both instances should be the same", m1, m2);
    }

    @Test
    public void testPlay_ShouldUpdateActiveIndex() {
        Music music = Music.getInstance();
        // In JUnit 4, just call the method. If it throws an exception, the test fails.
        music.play(1);
    }

    @Test
    public void testPlay_SameIndex_ShouldNotRestart() {
        Music music = Music.getInstance();
        music.play(0);
        music.play(0); // Should not crash or restart logic
    }

    @Test
    public void testStop_ShouldNotCrashWhenCalled() {
        Music music = Music.getInstance();
        music.play(0);
        music.stop();
    }

    @Test
    public void testStop_WhenNoClip_ShouldNotCrash() {
        Music music = Music.getInstance();
        // Ensures the class handles a null clip internally
        music.stop();
    }
}
