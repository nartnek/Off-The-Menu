package audio;
import org.junit.Test;

import static org.junit.Assert.*;

public class SoundEffectsUnitTest {

    @Test
    public void testSingleton_ShouldReturnSameInstance() {
        SoundEffects s1 = SoundEffects.getInstance();
        SoundEffects s2 = SoundEffects.getInstance();

        assertSame("Both instances should be the same singleton instance", s1, s2);
    }

    @Test
    public void testPlay_ShouldNotCrash() {
        SoundEffects sound = SoundEffects.getInstance();
        // Just call it; if it throws, JUnit 4 marks the test as failed automatically
        sound.play(0);
    }

    @Test
    public void testPlay_DifferentIndexes_ShouldNotCrash() {
        SoundEffects sound = SoundEffects.getInstance();
        sound.play(0);
        sound.play(1);
        sound.play(2);
    }

    @Test
    public void testPlay_MultipleCalls_ShouldNotCrash() {
        SoundEffects sound = SoundEffects.getInstance();
        for (int i = 0; i < 5; i++) {
            sound.play(0);
        }
    }

    // JUnit 4 way to test for a specific exception
    @Test(expected = ArrayIndexOutOfBoundsException.class)
    public void testPlay_InvalidIndex_ShouldThrowException() {
        SoundEffects sound = SoundEffects.getInstance();
        sound.play(100);
    }
}
