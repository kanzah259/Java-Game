package game;

import city.cs.engine.*;

public class Fugitive extends Walker {

    private static final Shape fugitiveShape = new PolygonShape(-0.64f,1.07f, -0.29f,0.41f, -0.11f,-1.98f, -1.41f,-1.98f, -1.97f,-0.52f, -1.28f,0.9f);

    private static final BodyImage fugitiveImage = new BodyImage("data/Cyborg_idle_cut.png", 4);

    private int credits;
    private int lives;

    public Fugitive(World w) { //this won't have any shape attached to it
        super(w, fugitiveShape); //calls methods of parents class
        addImage(fugitiveImage); //addImage is a method inside body
        credits = 0;
        lives = 3;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public void incrementCredits() {
        credits++;
    }

    public int getLives() {
        return lives;
    }

    public void decreaseLives() {
        this.lives = --lives;
        if (lives == -1) {
            System.exit(0);
        }
    }
}
