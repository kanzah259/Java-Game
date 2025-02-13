package game;

import city.cs.engine.*;

public class Fugitive extends DynamicBody {

    private static final Shape fugitiveShape = new BoxShape(1, 2);

    private static final BodyImage fugitiveImage = new BodyImage("data/3 Cyborg/Cyborg_idle.png", 4);

    private int credits;

    public Fugitive(World w) { //this won't have any shape attached to it
        super(w, fugitiveShape); //calls methods of parents class
        addImage(fugitiveImage); //addImage is a method inside body
        credits = 0;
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
}
