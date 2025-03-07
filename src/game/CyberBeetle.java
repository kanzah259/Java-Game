package game;

import city.cs.engine.*;

public class CyberBeetle extends Walker implements StepListener {

    private static final Shape cyberBeetleShape = new BoxShape(1, 2);

    private static final BodyImage [] cyberBeetleIdle = {
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle000.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle001.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle002.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle003.png", 4),
            new BodyImage("data/Ball and Chain Bot/ball_chain_bot_idle004.png", 4),
    };

    private int frameCount, idleCount;

    public CyberBeetle(World w) {
        super(w, cyberBeetleShape);
        addImage(cyberBeetleIdle[0]);
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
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
