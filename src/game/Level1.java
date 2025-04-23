package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class Level1 extends GameLevel {

    private Image background;

    private static SoundClip levelSound;
    static {
        try {
            levelSound = new SoundClip("data/Sounds/level1.wav");   // Open an audio input stream
            levelSound.loop();                              // Set it to continous playback (looping)
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            //code in here will deal with any errors
            //that might occur while loading/playing sound
            System.out.println("Error: " + e);
        }
    }

    public Level1(Game game) {
        super(game);
        background = new ImageIcon("data/backgrounds/background_night_city.jpg").getImage();

        Fugitive fugitive = new Fugitive(this);
        fugitive.setPosition(new Vec2(4, -5));
        fugitive.addCollisionListener(new FugitiveCollisions(fugitive, getGame()));
        setFugitive(fugitive);



        // make a suspended platform
        Shape platformShape = new PolygonShape(-1.66f,0.27f, 1.78f,0.28f, 1.81f,-0.84f, 1.07f,-1.21f, -0.21f,-1.29f, -1.57f,-1.01f, -1.8f,-0.47f);
        StaticBody platform1 = new StaticBody(this, platformShape);
        platform1.setPosition(new Vec2(10, -8));
        platform1.addImage(new BodyImage("data/platforms/platform-sci-fi.png", 6));


        Shape redPlatform = new PolygonShape(0.749f,0.114f, 0.771f,-0.126f, 0.377f,-0.229f, -0.771f,-0.217f, -0.834f,-0.08f, -0.811f,0.114f, -0.251f,0.171f, 0.623f,0.171f);
        StaticBody redPlatform1 = new StaticBody(this, redPlatform);
        redPlatform1.setPosition(new Vec2(17.5f, -0.8f));
        redPlatform1.addImage(new BodyImage("data/platforms/red-platform1.png", 6));

        StaticBody redPlatform2 = new StaticBody(this, redPlatform);
        redPlatform2.setPosition(new Vec2(31.5f, -0.8f));
        redPlatform2.addImage(new BodyImage("data/platforms/red-platform1.png", 6));


//        Shape purplePlatform = new PolygonShape(0.956f,-0.452f, 0.976f,-0.724f, 0.16f,-0.86f, -0.972f,-0.78f, -0.968f,-0.404f, 0.312f,-0.356f, 0.744f,-0.404f);
//        StaticBody purplePlatform1 = new StaticBody(this, purplePlatform);
//        purplePlatform1.setPosition(new Vec2(17.5f, -0.5f));
//        purplePlatform1.addImage(new BodyImage("data/platforms/purple-platform.png", 6));
//
//        StaticBody purplePlatform2 = new StaticBody(this, purplePlatform);
//        purplePlatform2.setPosition(new Vec2(35.5f, -0.5f));
//        purplePlatform2.addImage(new BodyImage("data/platforms/purple-platform.png", 6));

//        Portal portal = new Portal(this);
//        portal.setPosition(new Vec2(100f, -5));

        HealthPack healthPack = new HealthPack(this);
        healthPack.setPosition(new Vec2(-0.5f, -0.5f));

        Gem gem = new Gem(this);
        gem.putOn(redPlatform2);

        Ammo ammo = new Ammo(this);
        ammo.setPosition(new Vec2(27,-5));

        Gem gem2 = new Gem(this);
        gem2.setPosition(new Vec2(-15, -0.5f));

        Potion potion = new Potion(this);
        potion.setPosition(new Vec2(23, -0.5f));

        Enemy enemy = new Enemy(this);
        enemy.setPosition(new Vec2(33,-5));

        Enemy enemy2 = new Enemy(this);
        enemy2.setPosition(new Vec2(55,-5));

        Enemy enemy3 = new Enemy(this);
        enemy3.setPosition(new Vec2(60,-5));

        Enemy enemy4 = new Enemy(this);
        enemy4.setPosition(new Vec2(80,-5));

        Enemy enemy5 = new Enemy(this);
        enemy5.setPosition(new Vec2(-5,-5));

        Enemy enemy6 = new Enemy(this);
        enemy6.setPosition(new Vec2(40,-5));

        Enemy enemy7 = new Enemy(this);
        enemy7.setPosition(new Vec2(90,-5));

//        Stalker stalker = new Stalker(this);
//        stalker.setPosition(new Vec2(50,-5));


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
        return "Level 1";
    }
}
