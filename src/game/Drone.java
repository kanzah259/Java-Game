package game;

import city.cs.engine.*;

public class Drone extends Enemy {

    private static final Shape droneShape = new BoxShape(1, 2);

    private static final BodyImage droneImage = new BodyImage("data/Drone/Drone.png", 4);

    public Drone(World w) {
        super(w, droneShape);
        addImage(droneImage);
    }

    public Drone(World w, Shape s) {
        super(w, s);
        new GhostlyFixture(this, droneShape);

    }
}
