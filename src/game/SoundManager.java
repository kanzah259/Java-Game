package game;

import city.cs.engine.SoundClip;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;

public class SoundManager {
    private static SoundClip collectSound, transitionSound, gameOverSound;

    static {
        try {
            collectSound = new SoundClip("data/gametheme.wav");   // Open an audio input stream
            transitionSound = new SoundClip("data/gametheme.wav");   // Open an audio input stream
            gameOverSound = new SoundClip("data/gametheme.wav");   // Open an audio input stream
            //levelSound.loop();                              // Set it to continous playback (looping)
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            //code in here will deal with any errors
            //that might occur while loading/playing sound
            System.out.println("Error: " + e);
        }
    }

    public SoundManager() {
        //collectSound = transitionSound = gameOverSound = null;

    }



    public SoundClip getCollectSound() {
        return collectSound;
    }

    public SoundClip getTransitionSound() {
        return transitionSound;
    }

    public SoundClip getGameOverSound() {
        return gameOverSound;
    }
}

//make sound static for higher marks!!!
// GUI for higher marks like mute button etc
