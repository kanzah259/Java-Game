package game;

import city.cs.engine.*;

public class Fugitive extends Walker implements StepListener {

    private static final Shape fugitiveShape = new PolygonShape(-0.42f,1.0f, -0.12f,-1.98f, -1.53f,-2.0f, -1.87f,-0.52f, -1.21f,0.97f);

    private static final BodyImage [] idle = {
            new BodyImage("data/3 Cyborg/idle0.png", 4),
            new BodyImage("data/3 Cyborg/idle1.png", 4),
            new BodyImage("data/3 Cyborg/idle2.png", 4),
            new BodyImage("data/3 Cyborg/idle3.png", 4),
};

    private static final BodyImage [] hurt = {
            new BodyImage("data/3 Cyborg/hurt1.png", 4),
            new BodyImage("data/3 Cyborg/hurt2.png", 4),
    };

    private int frameCount, idleCount;
    private int hurtCount;

    private int credits;
    private int lives;
    private int gems;
    private int ammo;

    public Fugitive(World w) { //this won't have any shape attached to it
        super(w, fugitiveShape); //calls methods of parents class
        addImage(idle[0]); //addImage is a method inside body
        addImage(hurt[0]);
        credits = 0;
        lives = 3;
        gems = 0;
        ammo = 0;
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
        hurtCount = 0;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getLives() {
        return lives;
    }

    public void decreaseLives() {
        this.lives = --lives;
        if (lives == -1) {
            System.exit(0);
        }
            this.removeAllImages();
            addImage(hurt[++hurtCount % 2]);


    }

    public void increaseLives() {
        this.lives++;
    }

    public int getAmmo() {
        return ammo;
    }

    public void setAmmo(int ammo) {
        this.ammo = ammo;
    }

    public void setGems(int gems) {
        this.gems = gems;
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        frameCount++;
        if (frameCount % 15 == 0) {
            this.removeAllImages();
            addImage(idle[++idleCount % 4]);
        }

    }

    @Override
    public void postStep(StepEvent stepEvent) {

    }
}
