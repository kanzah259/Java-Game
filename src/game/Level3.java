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
 * The Level3 class contains all the features in Level 3 of the game
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class Level3 extends GameLevel{

    /**
     * Background for level 3
     */
    private Image background;

    /**
     * Soundclip for level 3 with exception handling
     */
    private static SoundClip levelSound;

    static {
        try {
            levelSound = new SoundClip("data/Sounds/level3.wav");   // Open an audio input stream
            levelSound.loop();                              // Set it to continous playback (looping)
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            //code in here will deal with any errors
            //that might occur while loading/playing sound
            System.out.println("Error: " + e);
        }
    }

    /**
     * Creates the background, platforms, collectibles, and enemies in level 3
     *
     * @param game the game which level 3 exists in
     */
    public Level3(Game game) {
        super(game);
        background = new ImageIcon("data/backgrounds/bg3.jpg").getImage();

        Shape platformShape = new PolygonShape(-1.66f,0.27f, 1.78f,0.28f, 1.81f,-0.84f, 1.07f,-1.21f, -0.21f,-1.29f, -1.57f,-1.01f, -1.8f,-0.47f);
        StaticBody platform1 = new StaticBody(this, platformShape);
        platform1.setPosition(new Vec2(18, -1));
        platform1.addImage(new BodyImage("data/platforms/platform-sci-fi.png", 6));

        Shape redPlatform = new PolygonShape(0.749f,0.114f, 0.771f,-0.126f, 0.377f,-0.229f, -0.771f,-0.217f, -0.834f,-0.08f, -0.811f,0.114f, -0.251f,0.171f, 0.623f,0.171f);
        StaticBody redPlatform1 = new StaticBody(this, redPlatform);
        redPlatform1.setPosition(new Vec2(8.5f, -4.5f));
        redPlatform1.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

        Gem gem = new Gem(this);
        gem.putOn(redPlatform1);

        Ammo ammo = new Ammo(this);
        ammo.setPosition(new Vec2(27,-5));

        HealthPack healthPack = new HealthPack(this);
        healthPack.setPosition(new Vec2(60, -5));

        HealthPack healthPack2 = new HealthPack(this);
        healthPack2.setPosition(new Vec2(76, -5));

        Gem gem2 = new Gem(this);
        gem2.setPosition(new Vec2(85, -5));

        Drone drone = new Drone(this);
        drone.setPosition(new Vec2(-9.5f, -10));

        Drone drone2 = new Drone(this);
        drone2.setPosition(new Vec2(15.5f, -10));

        Drone drone3 = new Drone(this);
        drone3.setPosition(new Vec2(15, 2));

        Drone drone4 = new Drone(this);
        drone4.setPosition(new Vec2(20, 0));

        Drone drone5 = new Drone(this);
        drone5.setPosition(new Vec2(35, -5));

        Drone drone6 = new Drone(this);
        drone6.setPosition(new Vec2(39, -5));

        Drone drone7 = new Drone(this);
        drone7.setPosition(new Vec2(70, -5));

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
        return "Level 3";
    }
}
