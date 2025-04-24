package game;

import city.cs.engine.SoundClip;
import org.jbox2d.common.Vec2;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

/**
 *
 * The Level5 class contains all the features in Level 5 of the game
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class Level5 extends GameLevel{

    /**
     * Background for level 1
     */
    private Image background;

    /**
     * Soundclip for level 5 with exception handling
     */
    private static SoundClip levelSound;

    static {
        try {
            levelSound = new SoundClip("data/Sounds/level5.wav");   // Open an audio input stream
            levelSound.loop();                              // Set it to continous playback (looping)
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            //code in here will deal with any errors
            //that might occur while loading/playing sound
            System.out.println("Error: " + e);
        }
    }

    /**
     * Creates the background, platforms, collectibles, and enemies in level 5
     *
     * @param game the game which level 5 exists in
     */
    public Level5(Game game) {
        super(game);
        background = new ImageIcon("data/backgrounds/bg5.jpg").getImage();

        Enemy enemy = new Enemy(this);
        enemy.setPosition(new Vec2(-10,-5));

        CyberBeetle cyberBeetle = new CyberBeetle(this);
        cyberBeetle.setPosition(new Vec2(0,-5));

        Ammo ammo = new Ammo(this);
        ammo.setPosition(new Vec2(27,-5));

        HealthPack healthPack = new HealthPack(this);
        healthPack.setPosition(new Vec2(13,-5));

        Gem gem = new Gem(this);
        gem.setPosition(new Vec2(17.5f,-2));

        CyberGuard cyberGuard = new CyberGuard(this);
        cyberGuard.setPosition(new Vec2(37,-2));

        Enemy enemy1 = new Enemy(this);
        enemy1.setPosition(new Vec2(46,-5));

        HealthPack healthPack1 = new HealthPack(this);
        healthPack1.setPosition(new Vec2(56,-5));

        CyberBeetle cyberBeetle1 = new CyberBeetle(this);
        cyberBeetle1.setPosition(new Vec2(63,-5));

        Drone drone1 = new Drone(this);
        drone1.setPosition(new Vec2(74,-5));

        CyberGuard cyberGuard1 = new CyberGuard(this);
        cyberGuard1.setPosition(new Vec2(83,-5));

        Enemy enemy2 = new Enemy(this);
        enemy2.setPosition(new Vec2(89,-5));

        Gem gem2 = new Gem(this);
        gem2.setPosition(new Vec2(97,-5));

    }

    /**
     * Indicates whether the level is complete or not
     * <p>
     * This field is set to true when the level is completed
     * </p>
     */
    @Override
    public boolean isComplete() {
        return false;
    }

    /**
     * @return The background
     */
    @Override
    public Image getBackground() {
        return background;
    }

    /**
     * @return The level sound
     */
    @Override
    public SoundClip getLevelSound() {
        return levelSound;
    }

    /**
     * @return The level name
     */
    @Override
    public String getLevelName() {
        return "Level 5";
    }
}
