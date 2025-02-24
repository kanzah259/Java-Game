package game;

import city.cs.engine.*;

public class Fugitive extends Walker {

    private static final Shape fugitiveShape = new BoxShape(1, 2);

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
        this.lives = lives=-1;
    }
}
