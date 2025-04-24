package game;

import city.cs.engine.SoundClip;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;

/**
 *
 * The SoundManager class handles sound files
 * <p>
 * It handles collectSound and transitionSound for every level
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class SoundManager {

    /**
     * SoundClips for collectSound and transitionSound with exception handling
     */
    private static SoundClip collectSound, transitionSound;

    static {
        try {
            collectSound = new SoundClip("data/Sounds/gem_collect.wav");   // Open an audio input stream
            transitionSound = new SoundClip("data/Sounds/levelTransition.wav");   // Open an audio input stream
            //levelSound.loop();                              // Set it to continous playback (looping)
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            //code in here will deal with any errors
            //that might occur while loading/playing sound
            System.out.println("Error: " + e);
        }
    }

    /**
     * SoundManager object is created
     */
    public SoundManager() {

    }

    /**
     * Gets the collectSound
     *
     * @return the collect sound
     */
    public SoundClip getCollectSound() {
        return collectSound;
    }

    /**
     * Gets the transitionSound
     *
     * @return the transition sound
     */
    public SoundClip getTransitionSound() {
        return transitionSound;
    }

}


