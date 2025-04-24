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
 * The Level4 class contains all the features in Level 4 of the game
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class Level4 extends GameLevel{

    /**
     * Background for level 4
     */
    private Image background;

    /**
     * Soundclip for level 4 with exception handling
     */
    private static SoundClip levelSound;

    static {
        try {
            levelSound = new SoundClip("data/Sounds/level4.wav");   // Open an audio input stream
            levelSound.loop();                              // Set it to continous playback (looping)
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            //code in here will deal with any errors
            //that might occur while loading/playing sound
            System.out.println("Error: " + e);
        }
    }

    /**
     * Creates the background, platforms, collectibles, and enemies in level 4
     *
     * @param game the game which level 4 exists in
     */
    public Level4(Game game) {
        super(game);
        background = new ImageIcon("data/backgrounds/bg-4new.jpg").getImage();

        Shape redPlatform = new PolygonShape(0.749f,0.114f, 0.771f,-0.126f, 0.377f,-0.229f, -0.771f,-0.217f, -0.834f,-0.08f, -0.811f,0.114f, -0.251f,0.171f, 0.623f,0.171f);
        StaticBody redPlatform3 = new StaticBody(this, redPlatform);
        redPlatform3.setPosition(new Vec2(30.5f, -3.8f));
        redPlatform3.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

        StaticBody redPlatform4 = new StaticBody(this, redPlatform);
        redPlatform4.setPosition(new Vec2(60.5f, -3.8f));
        redPlatform4.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

        StaticBody redPlatform5 = new StaticBody(this, redPlatform);
        redPlatform5.setPosition(new Vec2(65.5f, -3.8f));
        redPlatform5.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

        StaticBody redPlatform6 = new StaticBody(this, redPlatform);
        redPlatform6.setPosition(new Vec2(70.5f, -3.8f));
        redPlatform6.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

        StaticBody redPlatform7 = new StaticBody(this, redPlatform);
        redPlatform7.setPosition(new Vec2(75.5f, -3.8f));
        redPlatform7.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

        StaticBody redPlatform8 = new StaticBody(this, redPlatform);
        redPlatform8.setPosition(new Vec2(80.5f, -3.8f));
        redPlatform8.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

        Potion potion = new Potion(this);
        potion.putOn(redPlatform3);

        Ammo ammo = new Ammo(this);
        ammo.setPosition(new Vec2(27,-5));

        HealthPack healthPack = new HealthPack(this);
        healthPack.putOn(redPlatform4);

        CyberGuard cyberGuard = new CyberGuard(this);
        cyberGuard.setPosition(new Vec2(-10, -5));

        CyberGuard cyberGuard1 = new CyberGuard(this);
        cyberGuard1.setPosition(new Vec2(30, -5));

        CyberGuard cyberGuard2 = new CyberGuard(this);
        cyberGuard2.setPosition(new Vec2(36, -5));

        Gem gem2 = new Gem(this);
        gem2.setPosition(new Vec2(40, -5));

        CyberGuard cyberGuard4 = new CyberGuard(this);
        cyberGuard4.setPosition(new Vec2(63, -5));

        CyberGuard cyberGuard5 = new CyberGuard(this);
        cyberGuard5.setPosition(new Vec2(50, -5));

        CyberGuard cyberGuard6 = new CyberGuard(this);
        cyberGuard6.setPosition(new Vec2(79, -5));

        CyberGuard cyberGuard8 = new CyberGuard(this);
        cyberGuard8.setPosition(new Vec2(95, -5));

        CyberGuard cyberGuard9 = new CyberGuard(this);
        cyberGuard9.setPosition(new Vec2(50, -5));

        CyberGuard cyberGuard10 = new CyberGuard(this);
        cyberGuard10.setPosition(new Vec2(23,-5));

        Gem gem = new Gem(this);
        gem.putOn(redPlatform6);

        HealthPack healthPack2 = new HealthPack(this);
        healthPack2.putOn(redPlatform7);

        Gem gem1 = new Gem(this);
        gem1.setPosition(new Vec2(10,-5));

        HealthPack healthPack3 = new HealthPack(this);
        healthPack3.setPosition(new Vec2(18,-5));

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
        return "Level 4";
    }
}
