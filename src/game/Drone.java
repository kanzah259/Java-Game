package game;

import city.cs.engine.*;

public class Drone extends Walker implements StepListener {

    private static final Shape droneShape = new PolygonShape(-0.5f,1.73f, 1.87f,-0.38f, -0.78f,-1.77f, -1.95f,-1.04f, -1.32f,1.55f);

    private static final BodyImage [] droneIdle = {
            new BodyImage("data/Drone/drone_idle000.png", 4),
            new BodyImage("data/Drone/drone_idle001.png", 4),
            new BodyImage("data/Drone/drone_idle002.png", 4),
            new BodyImage("data/Drone/drone_idle003.png", 4),
            new BodyImage("data/Drone/drone_idle004.png", 4),
            new BodyImage("data/Drone/drone_idle005.png", 4),
            new BodyImage("data/Drone/drone_idle006.png", 4),
    };

    private int frameCount, idleCount;

    public Drone(World w) {
        super(w, droneShape);
        addImage(droneIdle[0]);
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
    }

    public Drone(World w, Shape s) {
        super(w, s);
        new GhostlyFixture(this, droneShape); //ghostly fixture on drone

    }

    @Override
    public void preStep(StepEvent stepEvent) {
        frameCount++;
        if (frameCount % 15 == 0) {
            this.removeAllImages();
            addImage(droneIdle[++idleCount % 7]);
        }
    }
    @Override
    public void postStep(StepEvent stepEvent) {

    }
}
