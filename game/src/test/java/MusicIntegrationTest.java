import org.junit.Test;
import static org.junit.Assert.*;
// import org.junit.jupiter.api.Assertions; // Remove this if it's here

public class MusicIntegrationTest {

    @Test
    public void testPlay_ShouldStartClip() { // Added 'public'
        Music music = Music.getInstance();
        music.play(0);
        assertNotNull(music.clip);
        assertTrue(music.clip.isOpen());
    }

    @Test
    public void testPlay_ShouldLoopContinuously() { // Added 'public'
        Music music = Music.getInstance();
        music.play(0);
        assertTrue(music.clip.isRunning());
    }

    @Test
    public void testPlay_SwitchTracks_ShouldNotCrash() { // Added 'public'
        Music music = Music.getInstance();
        music.play(0);
        try {
            music.play(1);
        } catch (Exception e) {
            fail("Should not have thrown exception: " + e.getMessage());
        }
    }

    @Test
    public void testStop_ShouldStopClip() { // Added 'public'
        Music music = Music.getInstance();
        music.play(0);
        music.stop();
        assertFalse(music.clip.isRunning());
    }
}
