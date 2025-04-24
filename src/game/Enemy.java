package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

/**
 *
 * The Enemy class which extends from Walker and implements StepListener
 * <p>
 * Enemy's idle animations are iterated through to give them a realistic effect
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class Enemy extends Walker implements StepListener {

    /**
     * Speed of drone is set to 4
     */
    private final int SPEED = 4;

    /**
     * Shape of enemy character
     */
    private static final Shape enemyShape = new PolygonShape(-0.7f, 0.94f, -0.34f, 0.25f, -0.1f, -1.98f, -1.6f, -1.98f, -1.63f, -0.66f, -1.46f, 0.53f, -1.08f, 0.9f);

    /**
     * An array of frames for enemy's idle animation
     */
    private static final BodyImage[] enemyIdle = {
            new BodyImage("data/2 Punk/enemy_idle000.png", 4),
            new BodyImage("data/2 Punk/enemy_idle001.png", 4),
            new BodyImage("data/2 Punk/enemy_idle002.png", 4),
            new BodyImage("data/2 Punk/enemy_idle003.png", 4),
    };

    /**
     * Initialises left and right as float variables
     * Tracks when enemy is facing left or right
     */
    private float left, right;

    /**
     * Sets the range of drone to 3
     */
    private final int RANGE = 3;

    /**
     * Keeps count of the array position for idle animation and the frame count
     */
    private int frameCount, idleCount;

    /**
     * Creates an enemy and places it into the world with animations using arrays
     *
     * @param w the world where the enemy is placed inside
     */
    public Enemy(World w) {
        super(w, enemyShape);
        addImage(enemyIdle[0]);
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
        startWalking(SPEED);
    }

    /**
     * Creates an enemy and places it into the world
     *
     * @param w the world where the enemy is placed inside
     * @param s the shape of the enemy
     */
    public Enemy(World w, Shape s) {
        super(w, s);
    }

    /**
     * Enemy follows a fixed path of its x position plus or minus the range value
     *
     * @param position sets the position in the world of enemy's origin point
     */
    @Override
    public void setPosition(Vec2 position) {
        super.setPosition(position);
        left = position.x-RANGE;
        right = position.x+RANGE;
    }

    /**
     * Called immediately before each simulation step
     * <p>
     * Every 15 seconds the idle array is iterated through making a realistic moving effect
     *
     * @param stepEvent signals the start and end of a simulation step
     */
    @Override
    public void preStep(StepEvent stepEvent) {
        if (getPosition().x > right){
            startWalking(-SPEED);
        }
        if (getPosition().x < left){
            startWalking(SPEED);
        }

        frameCount++;
        if (frameCount % 15 == 0) {
            this.removeAllImages();
            addImage(enemyIdle[++idleCount % 4]);
        }
    }

    /**
     * Called immediately after each simulation step
     *
     * @param stepEvent signals the start and end of a simulation step
     */
    @Override
    public void postStep (StepEvent stepEvent){

    }
}

