package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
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

        Shape platformShape = new PolygonShape(-1.66f,0.27f, 1.78f,0.28f, 1.81f,-0.84f, 1.07f,-1.21f, -0.21f,-1.29f, -1.57f,-1.01f, -1.8f,-0.47f);
        StaticBody platform1 = new StaticBody(this, platformShape);
        platform1.setPosition(new Vec2(78, -2.5f));
        platform1.addImage(new BodyImage("data/platforms/platform-sci-fi.png", 6));

        Shape redPlatform = new PolygonShape(0.749f,0.114f, 0.771f,-0.126f, 0.377f,-0.229f, -0.771f,-0.217f, -0.834f,-0.08f, -0.811f,0.114f, -0.251f,0.171f, 0.623f,0.171f);
        StaticBody redPlatform1 = new StaticBody(this, redPlatform);
        redPlatform1.setPosition(new Vec2(85f, -4.5f));
        redPlatform1.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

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

        Gem gem1 = new Gem(this);
        gem1.setPosition(new Vec2(56,-5));

        CyberBeetle cyberBeetle1 = new CyberBeetle(this);
        cyberBeetle1.setPosition(new Vec2(63,-5));

        Drone drone1 = new Drone(this);
        drone1.setPosition(new Vec2(74,-5));

        Drone drone2 = new Drone(this);
        drone2.setPosition(new Vec2(15.5f, -10));

        Drone drone3 = new Drone(this);
        drone3.setPosition(new Vec2(15, 2));

        Drone drone5 = new Drone(this);
        drone5.setPosition(new Vec2(35, -5));

        Drone drone6 = new Drone(this);
        drone6.setPosition(new Vec2(53, -5));

        Drone drone7 = new Drone(this);
        drone7.setPosition(new Vec2(70, -5));

        CyberGuard cyberGuard1 = new CyberGuard(this);
        cyberGuard1.setPosition(new Vec2(83,-5));

        Enemy enemy2 = new Enemy(this);
        enemy2.setPosition(new Vec2(89,-5));

        Gem gem2 = new Gem(this);
        gem2.setPosition(new Vec2(97,-5));

        Gem gem3 = new Gem(this);
        gem3.putOn(platform1);

        Ammo ammo1 = new Ammo(this);
        ammo1.putOn(redPlatform1);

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
