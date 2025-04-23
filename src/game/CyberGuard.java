package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class CyberGuard extends Enemy implements StepListener {

    private final int SPEED = 4;

    private static final Shape cyberGuardShape = new PolygonShape(-0.42f,0.95f, -0.12f,-0.17f, -0.01f,-1.98f, -1.62f,-1.98f, -1.84f,-0.34f, -1.02f,1.02f);

    private static final BodyImage [] cyberGuardIdle = {
            new BodyImage("data/1 Biker/cyberGuard_idle000.png", 4),
            new BodyImage("data/1 Biker/cyberGuard_idle001.png", 4),
            new BodyImage("data/1 Biker/cyberGuard_idle002.png", 4),
            new BodyImage("data/1 Biker/cyberGuard_idle003.png", 4),
    };

    private float left, right;
    private final int RANGE = 3;

    private int frameCount, idleCount;

    public CyberGuard(World w) {
        super(w, cyberGuardShape);
        addImage(cyberGuardIdle[0]);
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

    @Override
    public void postStep(StepEvent stepEvent) {

    }
}
