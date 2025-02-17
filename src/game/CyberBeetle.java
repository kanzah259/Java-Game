package game;

import city.cs.engine.BodyImage;
import city.cs.engine.BoxShape;
import city.cs.engine.Shape;
import city.cs.engine.World;

public class CyberBeetle extends Enemy {

    private static final Shape cyberBeetleShape = new BoxShape(1, 2);

    private static final BodyImage cyberBeetleImage = new BodyImage("data/Ball and Chain Bot/idle.png", 4);

    public CyberBeetle(World w) {
        super(w, cyberBeetleShape);
        addImage(cyberBeetleImage);
    }

//    public CyberBeetle(World w, Shape s) {
//        super(w, s);
//    } don't need this extra constructor
}
