package game;

import city.cs.engine.BodyImage;
import city.cs.engine.BoxShape;
import city.cs.engine.Shape;
import city.cs.engine.World;

public class Drone extends Enemy {

    private static final Shape droneShape = new BoxShape(1, 2);

    private static final BodyImage droneImage = new BodyImage("data/Drone/Drone.png", 4);

    public Drone(World w) {
        super(w, droneShape);
        addImage(droneImage);
    }

//    public Drone(World w, Shape s) {
//        super(w, s);
//    } dont need this extra constructor
}
