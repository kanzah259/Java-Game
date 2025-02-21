package game;

import city.cs.engine.BodyImage;
import city.cs.engine.BoxShape;
import city.cs.engine.Shape;
import city.cs.engine.World;

public class CyberGuard extends Enemy {

    private static final Shape cyberGuardShape = new BoxShape(1, 2);

    private static final BodyImage cyberGuardImage = new BodyImage("data/Biker_idle_cut.png", 4);

    public CyberGuard(World w) {
        super(w, cyberGuardShape);
        addImage(cyberGuardImage);
    }
}
