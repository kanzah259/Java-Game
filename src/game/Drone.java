package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

/**
 *
 * The Drone class which extends from Enemy superclass
 * <p>
 * Drone's idle animations are iterated through to give them a realistic effect
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class Drone extends Enemy implements StepListener {

    /**
     * Speed of drone is set to 1
     */
    private final int SPEED = 1;

    /**
     * Shape of drone character
     */
    private static final Shape droneShape = new PolygonShape(-0.5f,1.73f, 1.87f,-0.38f, -0.78f,-1.77f, -1.95f,-1.04f, -1.32f,1.55f);

    /**
     * An array of frames for drone's idle animation
     */
    private static final BodyImage [] droneIdle = {
            new BodyImage("data/Drone/drone_idle000.png", 4),
            new BodyImage("data/Drone/drone_idle001.png", 4),
            new BodyImage("data/Drone/drone_idle002.png", 4),
            new BodyImage("data/Drone/drone_idle003.png", 4),
            new BodyImage("data/Drone/drone_idle004.png", 4),
            new BodyImage("data/Drone/drone_idle005.png", 4),
            new BodyImage("data/Drone/drone_idle006.png", 4),
    };

    /**
     * Initialises left and right as float variables
     * Tracks when drone is facing left or right
     */
    private float left, right;

    /**
     * Sets the range of drone to 8
     */
    private final int RANGE = 8;

    /**
     * Keeps count of the array position for idle animation and the frame count
     */
    private int frameCount, idleCount;

    /**
     * Creates a drone and places it into the world with animations using arrays
     *
     * @param w the world where the drone is placed inside
     */
    public Drone(World w) {
        super(w, droneShape);
        addImage(droneIdle[0]);
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
        startWalking(SPEED);
        setGravityScale(0);
    }

    /**
     * Adds a ghostly fixture to drone and sets gravity to zero
     *
     * @param w the world where the drone is placed inside
     */
    public Drone(World w, Shape s) {
        super(w, s);
        new GhostlyFixture(this, droneShape); //ghostly fixture on drone
        setGravityScale(0);
    }

    /**
     * Drone follows a fixed path of its x position plus or minus the range value
     *
     * @param position sets the position in the world of drone's origin point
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
            addImage(droneIdle[++idleCount % 7]);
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
}
