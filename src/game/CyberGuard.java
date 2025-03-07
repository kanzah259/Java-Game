package game;

import city.cs.engine.*;

public class CyberGuard extends Walker implements StepListener {

    private static final Shape cyberGuardShape = new PolygonShape(-0.42f,0.95f, -0.12f,-0.17f, -0.01f,-1.98f, -1.62f,-1.98f, -1.84f,-0.34f, -1.02f,1.02f);

    private static final BodyImage [] cyberGuardIdle = {
            new BodyImage("data/1 Biker/cyberGuard_idle000.png", 4),
            new BodyImage("data/1 Biker/cyberGuard_idle001.png", 4),
            new BodyImage("data/1 Biker/cyberGuard_idle002.png", 4),
            new BodyImage("data/1 Biker/cyberGuard_idle003.png", 4),
    };

    private int frameCount, idleCount;

    public CyberGuard(World w) {
        super(w, cyberGuardShape);
        addImage(cyberGuardIdle[0]);
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
    }

    @Override
    public void preStep(StepEvent stepEvent) {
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
