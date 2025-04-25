package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

/**
 *
 * The CyberBeetle class which extends from Enemy superclass
 * <p>
 * CyberBeetle's idle animations are iterated through to give them a realistic effect
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class CyberBeetle extends Enemy implements StepListener {

    /**
     * Speed of cyberBeetle is set to 2
     */
    private final int SPEED = 2;

    /**
     * Shape of cyberbeetle character
     */
    private static final Shape cyberBeetleShape = new PolygonShape(1.73f,1.3f, 1.11f,-1.28f, -0.78f,-1.39f, -0.8f,1.3f);

    /**
     * An array of frames for cyberbeetle's idle animation
     */
    private static final BodyImage [] cyberBeetleIdle = {
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle000.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle001.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle002.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle003.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle004.png", 4),
    };

    /**
     * Keeps count of the array position for idle animation and the frame count
     */
    private int frameCount, idleCount;

    /**
     * Initialises left and right as float variables
     * Tracks when cyberBeetle is facing left or right
     */
    private float left, right;

    /**
     * Sets the range of cyberbeetle to 6
     */
    private final int RANGE = 6;

    /**
     * Creates a cyberbeetle and places it into the world with animations using arrays
     *
     * @param w the world where the cyberbeetle is placed inside
     */
    public CyberBeetle(World w) {
        super(w, cyberBeetleShape);
        addImage(cyberBeetleIdle[0]);
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
        startWalking(SPEED);
    }

    /**
     * Cyberbeetle follows a fixed path of its x position plus or minus the range value
     *
     * @param position sets the position in the world of cyberbeetle's origin point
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
            addImage(cyberBeetleIdle[++idleCount % 5]);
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
