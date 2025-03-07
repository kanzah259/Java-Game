package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Enemy extends Walker implements StepListener {

    private final int SPEED = 4;

    private static final Shape enemyShape = new PolygonShape(-0.7f, 0.94f, -0.34f, 0.25f, -0.1f, -1.98f, -1.6f, -1.98f, -1.63f, -0.66f, -1.46f, 0.53f, -1.08f, 0.9f);

    private static final BodyImage[] enemyIdle = {
            new BodyImage("data/2 Punk/enemy_idle000.png", 4),
            new BodyImage("data/2 Punk/enemy_idle001.png", 4),
            new BodyImage("data/2 Punk/enemy_idle002.png", 4),
            new BodyImage("data/2 Punk/enemy_idle003.png", 4),
    };

    private float left, right;
    private final int RANGE = 3;

    private int frameCount, idleCount;

    public Enemy(World w) {
        super(w, enemyShape);
//        addImage(enemyImage);
        addImage(enemyIdle[0]);
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
        startWalking(SPEED);
    }

    public Enemy(World w, Shape s) {
        super(w, s);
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
            addImage(enemyIdle[++idleCount % 4]);
        }
    }
        @Override
        public void postStep (StepEvent stepEvent){

        }
}

