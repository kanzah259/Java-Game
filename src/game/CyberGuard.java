package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

/**
 *
 * The CyberGuard class which extends from Enemy superclass
 * <p>
 * CyberBeetle's idle animations are iterated through to give them a realistic effect
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class CyberGuard extends Enemy implements StepListener {

    /**
     * Speed of cyberGeetle is set to 4
     */
    private final int SPEED = 4;

    /**
     * Shape of cyberGuard character
     */
    private static final Shape cyberGuardShape = new PolygonShape(-0.42f,0.95f, -0.12f,-0.17f, -0.01f,-1.98f, -1.62f,-1.98f, -1.84f,-0.34f, -1.02f,1.02f);

    /**
     * An array of frames for cyberGuard's idle animation
     */
    private static final BodyImage [] cyberGuardIdle = {
            new BodyImage("data/1 Biker/cyberGuard_idle000.png", 4),
            new BodyImage("data/1 Biker/cyberGuard_idle001.png", 4),
            new BodyImage("data/1 Biker/cyberGuard_idle002.png", 4),
            new BodyImage("data/1 Biker/cyberGuard_idle003.png", 4),
    };

    /**
     * Initialises left and right as float variables
     * Tracks when cyberGuard is facing left or right
     */
    private float left, right;

    /**
     * Sets the range of cyberbeetle to 3
     */
    private final int RANGE = 3;

    /**
     * Keeps count of the array position for idle animation and the frame count
     */
    private int frameCount, idleCount;

    /**
     * Creates a cyberguard and places it into the world with animations using arrays
     *
     * @param w the world where the cyberGuard is placed inside
     */
    public CyberGuard(World w) {
        super(w, cyberGuardShape);
        addImage(cyberGuardIdle[0]);
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
        startWalking(SPEED);
    }

    /**
     * Cyberguard follows a fixed path of its x position plus or minus the range value
     *
     * @param position sets the position in the world of cyberguard's origin point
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
            addImage(cyberGuardIdle[++idleCount % 4]);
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
