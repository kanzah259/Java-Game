package game;

import city.cs.engine.*;

public class CyberGuard extends Enemy {

    private static final Shape cyberGuardShape = new PolygonShape(-0.42f,0.95f, -0.12f,-0.17f, -0.01f,-1.98f, -1.62f,-1.98f, -1.84f,-0.34f, -1.02f,1.02f);

    private static final BodyImage cyberGuardImage = new BodyImage("data/Biker_idle_cut.png", 4);

    public CyberGuard(World w) {
        super(w, cyberGuardShape);
        addImage(cyberGuardImage);
    }
}
