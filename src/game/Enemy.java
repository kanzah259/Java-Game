package game;

import city.cs.engine.*;

public class Enemy extends Walker implements StepListener {

    private static final Shape enemyShape = new PolygonShape(-0.7f, 0.94f, -0.34f, 0.25f, -0.1f, -1.98f, -1.6f, -1.98f, -1.63f, -0.66f, -1.46f, 0.53f, -1.08f, 0.9f);

    private static final BodyImage enemyImage = new BodyImage("data/Punk_idle_cut.png", 4);

    private static final BodyImage[] enemyIdle = {
            new BodyImage("data/2 Punk/enemy_idle000.png", 4),
            new BodyImage("data/2 Punk/enemy_idle001.png", 4),
            new BodyImage("data/2 Punk/enemy_idle002.png", 4),
            new BodyImage("data/2 Punk/enemy_idle003.png", 4),
    };

    private int frameCount, idleCount;

    public Enemy(World w) {
        super(w, enemyShape);
//        addImage(enemyImage);
        addImage(enemyIdle[0]);
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
    }

    public Enemy(World w, Shape s) {
        super(w, s);
    }


    @Override
    public void preStep(StepEvent stepEvent) {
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

