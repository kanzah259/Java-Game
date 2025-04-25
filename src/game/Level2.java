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
 * The Level2 class contains all the features in Level 2 of the game
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class Level2 extends GameLevel{

    /**
     * Background for level 2
     */
    private Image background;

    /**
     * Soundclip for level 2 with exception handling
     */
    private static SoundClip levelSound;

    static {
        try {
            levelSound = new SoundClip("data/Sounds/level2.wav");   // Open an audio input stream
            levelSound.loop();                              // Set it to continous playback (looping)
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            //code in here will deal with any errors
            //that might occur while loading/playing sound
            System.out.println("Error: " + e);
        }
    }

    /**
     * Creates the background, platforms, collectibles, and enemies in level 2
     *
     * @param game the game which level 2 exists in
     */
    public Level2(Game game) {
        super(game);
        background = new ImageIcon("data/backgrounds/sky-bg.jpg").getImage();


        // make a suspended platform
        Shape platformShape = new PolygonShape(-1.66f,0.27f, 1.78f,0.28f, 1.81f,-0.84f, 1.07f,-1.21f, -0.21f,-1.29f, -1.57f,-1.01f, -1.8f,-0.47f);
        StaticBody platform1 = new StaticBody(this, platformShape);
        platform1.setPosition(new Vec2(18, -8));
        platform1.addImage(new BodyImage("data/platforms/platform-sci-fi.png", 6));

        Shape redPlatform = new PolygonShape(0.749f,0.114f, 0.771f,-0.126f, 0.377f,-0.229f, -0.771f,-0.217f, -0.834f,-0.08f, -0.811f,0.114f, -0.251f,0.171f, 0.623f,0.171f);
        StaticBody redPlatform3 = new StaticBody(this, redPlatform);
        redPlatform3.setPosition(new Vec2(10.5f, -0.5f));
        redPlatform3.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

        StaticBody redPlatform4 = new StaticBody(this, redPlatform);
        redPlatform4.setPosition(new Vec2(1.5f, -0.3f));
        redPlatform4.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

        StaticBody redPlatform5 = new StaticBody(this, redPlatform);
        redPlatform5.setPosition(new Vec2(35.5f, -0.7f));
        redPlatform5.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

        StaticBody platform2 = new StaticBody(this, platformShape);
        platform2.setPosition(new Vec2(49, -5));
        platform2.addImage(new BodyImage("data/platforms/platform-sci-fi.png", 6));

        HealthPack healthPack = new HealthPack(this);
        healthPack.setPosition(new Vec2(8.2f, -0.5f));

        Gem gem = new Gem(this);
        gem.setPosition(new Vec2(47, -0.5f));

        Ammo ammo = new Ammo(this);
        ammo.setPosition(new Vec2(22,-5));

        Gem gem2 = new Gem(this);
        gem2.setPosition(new Vec2(-20, -0.5f));

        Gem gem3 = new Gem(this);
        gem3.putOn(redPlatform4);

        Gem gem4 = new Gem(this);
        gem4.putOn(platform2);

        Ammo ammo2 = new Ammo(this);
        ammo2.putOn(redPlatform5);

        HealthPack healthPack2 = new HealthPack(this);
        healthPack2.setPosition(new Vec2(77, -0.5f));

        Potion potion2 = new Potion(this);
        potion2.setPosition(new Vec2(90, -0.5f));

        Potion potion = new Potion(this);
        potion.putOn(redPlatform3);

        CyberBeetle cyberBeetle = new CyberBeetle(this);
        cyberBeetle.setPosition(new Vec2(-11, -0.5f));

        CyberBeetle cyberBeetle2 = new CyberBeetle(this);
        cyberBeetle2.setPosition(new Vec2(39, -0.5f));

        CyberBeetle cyberBeetle3 = new CyberBeetle(this);
        cyberBeetle3.setPosition(new Vec2(53, -0.5f));

        CyberBeetle cyberBeetle4 = new CyberBeetle(this);
        cyberBeetle4.setPosition(new Vec2(62, -0.5f));

        CyberBeetle cyberBeetle5 = new CyberBeetle(this);
        cyberBeetle5.setPosition(new Vec2(70, -0.5f));

        CyberBeetle cyberBeetle6 = new CyberBeetle(this);
        cyberBeetle6.setPosition(new Vec2(83, -0.5f));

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
        return "Level 2";
    }
}
