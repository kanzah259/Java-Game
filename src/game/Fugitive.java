package game;

import city.cs.engine.*;

public class Fugitive extends DynamicBody {

    private static final Shape fugitiveShape = new BoxShape(1, 2);

    private static final BodyImage fugitiveImage = new BodyImage("data/cyberpunk-street.png", 4);

    public Fugitive(World w) { //this wont have any shape attached to it
        super(w, fugitiveShape); //calls methods of parents class
        addImage(fugitiveImage); //addImage is a method inside body
    }
}
