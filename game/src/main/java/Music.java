import java.net.URL;

import javax.sound.sampled.Clip;

/**
 * Manages and controls music tracks used by this game.
 * Music files can be accessed by indexing an array which contains the URLs of the files.
 *
 * @author Ken Tran
 * @see Audio
 */
public class Music extends Audio {
    private static Music musicInstance = null;
    private int activeIndex = -1;

    /**
     * Constructs a new Music object and saves the music files to a URL array.
     * This audio array can be resized as more music tracks are needed.
     * Volume of the music is also loaded from the configuration file.
     *
     */
    private Music() {
        super();

        audioURL = new URL[1];
        audioURL[0] = getClass().getResource("/sounds/sfx_background_music.wav");

        // volumeScale = settings.getMusicVolume();
    }

    /**
     * @return singleton instance of Music
     */
    public static Music getInstance() {
        if (musicInstance == null) {
            musicInstance = new Music();
        }

        return musicInstance;
    }

    /**
     * Plays the music file at position index in the URL array.
     * Music track is loops until the stop method is called.
     *
     * @param index index of the file in URL array
     */
    public void play(int index) {
        if (clip != null && clip.isActive() && activeIndex == index) {
            return; // Already playing this track
        }
        if (clip != null && clip.isActive()) {
            clip.stop();
        }

        activeIndex = index;
        setFile(index);
        clip.loop(Clip.LOOP_CONTINUOUSLY);
        clip.start();
    }

    /**
     * Stops the music file that is currently being played.
     */
    public void stop() {
        if (clip != null) {
            clip.stop();
            activeIndex = -1;
        }
    }
}