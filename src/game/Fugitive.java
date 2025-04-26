package game;
import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

/**
 *
 * The Fugitive class is for the main character in the game
 * <p>
 * Fugitive's idle and hurt animations are iterated through and credits, lives and ammo are kept track of
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */

public class Fugitive extends Walker implements StepListener {

    /**
     * Shape of fugitive character
     */
    private static final Shape fugitiveShape = new PolygonShape(-0.42f, 1.0f, -0.12f, -1.98f, -1.53f, -2.0f, -1.87f, -0.52f, -1.21f, 0.97f);

    /**
     * An array of frames for fugitive's idle animation
     */
    private static final BodyImage[] idle = {
            new BodyImage("data/3 Cyborg/idle0.png", 4),
            new BodyImage("data/3 Cyborg/idle1.png", 4),
            new BodyImage("data/3 Cyborg/idle2.png", 4),
            new BodyImage("data/3 Cyborg/idle3.png", 4),
    };

    /**
     * An array of frames for fugitive's hurt animation
     */
    private static final BodyImage[] hurt = {
            new BodyImage("data/3 Cyborg/hurt1.png", 4),
            new BodyImage("data/3 Cyborg/hurt2.png", 4),
    };

    /**
     * Indicates what direction the player is facing
     * True if the player is facing right
     */
    boolean isFacingRight = true;

    /**
     * Keeps count of the array positions for idle and hurt animations
     */
    private int frameCount, idleCount;
    private int hurtCount;

    /**
     * Counter for fugitive's credits, lives and ammo
     */
    private int credits;
    private int lives;
    private int ammo;

    /**
     * Creates a fugitive and places it into the world with animations using arrays
     *
     * @param w the world where the fugitive is placed inside
     */
    public Fugitive(World w) { //this won't have any shape attached to it
        super(w, fugitiveShape); //calls methods of parents class
        addImage(idle[0]); //addImage is a method inside body
        addImage(hurt[0]);
        credits = 0;
        lives = 3;
        ammo = 0;
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
        hurtCount = 0;
    }

    /**
     * @return The Fugitive's credits
     */
    public int getCredits() {
        return credits;
    }

    /**
     * @param credits The number of credits the player has
     */
    public void setCredits(int credits) {
        this.credits = credits;
    }

    /**
     * @return The Fugitive's lives
     */
    public int getLives() {
        return lives;
    }

    /**
     * Decreases the players lives
     * If lives are below zero then the game ends
     * When lives reduce the hurt animation array is iterated through
     */
    public void decreaseLives() {
        this.lives = --lives;

        if (lives == -1) {
            System.exit(0);
        }
        this.removeAllImages();
        addImage(hurt[++hurtCount % 2]);
    }

    /**
     * Fugitive's lives increase
     */
    public void increaseLives() {
        this.lives++;
    }

    /**
     * @return The Fugitive's ammo
     */
    public int getAmmo() {
        return ammo;
    }

    /**
     * Fugitive's ammo decreases
     */
    public void decreaseAmmo() {
        this.ammo = --ammo;
    }

    /**
     * @param ammo The number of ammo the player has
     */
    public void setAmmo(int ammo) {
        this.ammo = ammo;
    }

    /**
     * Loads a Gun and shoots a projectile
     * <p>
     * Shoots projectile in direction that Fugitive is facing
     * If projectile hits another object it destroys it
     * Projectile itself is destroyed after collision to avoid cluttering the scene
     * <p>
     * It is called when the player pressed key 'F' during gameplay
     */
    public void shoot() {

        boolean projectileImpact = true;

        Shape projectileShape = new CircleShape(0.5f);
        BodyImage image = new BodyImage("data/shooting/Guns/1_1.png", 2);
        addImage(image);
        DynamicBody projectile = new DynamicBody(getWorld(), projectileShape);
        projectile.setFillColor(Color.pink);
        projectile.setGravityScale(0);

        projectile.addCollisionListener(new CollisionListener() {

            @Override
            public void collide(CollisionEvent collisionEvent) {
                if (projectileImpact) {
                    projectile.destroy();
                    collisionEvent.getOtherBody().destroy();
                } projectile.destroy();
            }
        });
        projectile.setPosition(new Vec2(this.getPosition().x+3, this.getPosition().y+0.5f));
        projectile.setLinearVelocity(new Vec2(15, 0));
        if (!isFacingRight) {
            projectile.setLinearVelocity(new Vec2(-15, 0));
            projectile.setPosition(new Vec2(this.getPosition().x-3, this.getPosition().y-0.5f));
            BodyImage imageFlipped = new BodyImage("data/shooting/1_1-ezgif.com-reverse.png", 2);
            addImage(imageFlipped);
        }

    }

    /**
     * Loads a Rocket Launcher weapon and shoots a projectile
     * <p>
     * Shoots projectile in direction that Fugitive is facing
     * If projectile hits another object it destroys it
     * Projectile itself is destroyed after collision to avoid cluttering the scene
     * <p>
     * It is called when the player pressed key 'L' and if ammo is collected during gameplay
     */
    public void launcher() {

        boolean projectileImpact = true;

        Shape projectileShape = new CircleShape(0.7f);
        BodyImage image = new BodyImage("data/shooting/Guns/3_1.png", 2);
        addImage(image);
        DynamicBody projectile = new DynamicBody(getWorld(), projectileShape);
        projectile.setFillColor(Color.ORANGE);
        projectile.setGravityScale(0);

        projectile.addCollisionListener(new CollisionListener() {

            @Override
            public void collide(CollisionEvent collisionEvent) {
                if (projectileImpact) {
                    projectile.destroy();
                    collisionEvent.getOtherBody().destroy();
                } projectile.destroy();
            }
        });
        projectile.setPosition(new Vec2(this.getPosition().x+3, this.getPosition().y+0.5f));
        projectile.setLinearVelocity(new Vec2(15, 0));
        if (!isFacingRight) {
            projectile.setLinearVelocity(new Vec2(-15, 0));
            projectile.setPosition(new Vec2(this.getPosition().x-3, this.getPosition().y-0.5f));
            BodyImage imageFlipped = new BodyImage("data/shooting/3_1-ezgif.com-reverse.png", 2);
            addImage(imageFlipped);
        }

    }

    /**
     * @param position sets the position in the world of fugitive's origin point
     */
    @Override
    public void setPosition(Vec2 position) {
        super.setPosition(position);
    }


    /**
     * Called immediately before each simulation step
     * <p>
     * Every 15 seconds the idle array is iterated through making a realistic moving effect
     * If Fugitive is not facing right then it is flipped the other direction
     *
     * @param stepEvent signals the start and end of a simulation step
     */
    @Override
    public void preStep(StepEvent stepEvent) {

        frameCount++;
        if (frameCount % 15 == 0) {
            if (isFacingRight) {
            this.removeAllImages();
            addImage(idle[++idleCount % 4]); }
            else {
                this.removeAllImages();
                AttachedImage sprite = addImage(idle[++idleCount % 4]);
                sprite.flipHorizontal();
            }

        }

    }

    /**
     * Called immediately after each simulation step
     *
     * @param stepEvent signals the start and end of a simulation step
     */
    @Override
    public void postStep(StepEvent stepEvent) {

    }

    /**
     * @param facingRight sets Fugitive to face right
     */
    public void setFacingRight(boolean facingRight) {
        isFacingRight = facingRight;
    }
}


