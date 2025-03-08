package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class CyberBeetle extends Enemy implements StepListener {

    private final int SPEED = 1;

    private static final Shape cyberBeetleShape = new PolygonShape(1.73f,1.3f, 1.11f,-1.28f, -0.78f,-1.39f, -0.8f,1.3f);

    private static final BodyImage [] cyberBeetleIdle = {
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle000.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle001.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle002.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle003.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle004.png", 4),
    };

    private int frameCount, idleCount;

    private float left, right;
    private final int RANGE = 8;

    public CyberBeetle(World w) {
        super(w, cyberBeetleShape);
        addImage(cyberBeetleIdle[0]);
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
        startWalking(SPEED);
    }

    @Override
    public void setPosition(Vec2 position) {
        super.setPosition(position);
        left = position.x-RANGE;
        right = position.x+RANGE;
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        frameCount++;
        if (frameCount % 15 == 0) {
            this.removeAllImages();
            addImage(cyberBeetleIdle[++idleCount % 5]);
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {

    }

//    public CyberBeetle(World w, Shape s) {
//        super(w, s);
//    } don't need this extra constructor
}
