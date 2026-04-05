package audio;
import org.junit.Test;


import org.junit.Before;
import static org.junit.Assert.*;
import javax.sound.sampled.FloatControl;

public class SoundEffectsIntegrationTest {

    private SoundEffects sfx;

    @Before
    public void setup() {
        sfx = SoundEffects.getInstance();
    }

    @Test
    public void testPlay_ShouldLoadSpecificClip() {
        // Test index 0 (sfx_pickup.wav)
        sfx.play(0);

        assertNotNull("Clip should not be null", sfx.clip);
        assertTrue("Clip must be open to play sound", sfx.clip.isOpen());

        // If it just started, the position should be near 0
        assertEquals("Clip should start at the beginning", 0, sfx.clip.getMicrosecondPosition());
    }

    @Test
    public void testPlay_ShouldApplyCorrectVolume() {
        sfx.play(1); // sfx_pigdeath.wav

        // Pull the actual control from the clip to see if play() worked
        FloatControl volume = (FloatControl) sfx.clip.getControl(FloatControl.Type.MASTER_GAIN);

        // Your code sets it to -15f
        assertEquals("Volume should be set to -15.0 decibels", -15.0f, volume.getValue(), 0.01f);
    }

    @Test
    public void testPlay_SequentialSwitching() {
        // Play first sound
        sfx.play(2); // sfx_zap.wav
        assertNotNull(sfx.clip);

        // Immediately play another sound
        sfx.play(5); // select.wav

        // Check if the clip updated to a new valid state
        assertTrue("New clip should be open after switching", sfx.clip.isOpen());
        assertEquals("New clip should be at the start", 0, sfx.clip.getMicrosecondPosition());
    }

    @Test(expected = ArrayIndexOutOfBoundsException.class)
    public void testPlay_InvalidIndex_ShouldFail() {
        // Your array size is 7 (0-6). 99 should crash it.
        sfx.play(99);
    }
}
