package game;

import city.cs.engine.SoundClip;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class Level2 extends GameLevel{

    private Image background;

    private static SoundClip levelSound;

    static {
        try {
            levelSound = new SoundClip("data/Sounds/sci-fi.wav");   // Open an audio input stream
            levelSound.loop();                              // Set it to continous playback (looping)
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            //code in here will deal with any errors
            //that might occur while loading/playing sound
            System.out.println("Error: " + e);
        }
    }

    public Level2(Game game) {
        super(game);
        background = new ImageIcon("data/backgrounds/sky-bg.jpg").getImage();

    }

    @Override
    public boolean isComplete() {
        return false;
    }

    @Override
    public Image getBackground() {
        return background;
    }

    @Override
    public SoundClip getLevelSound() {
        return levelSound;
    }

    @Override
    public String getLevelName() {
        return "Level 2";
    }

}
