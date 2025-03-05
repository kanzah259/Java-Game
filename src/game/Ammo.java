package game;

import city.cs.engine.*;

public class Ammo extends DynamicBody {

    private static final Shape shape = new PolygonShape(1.1f,1.3f, 1.39f,0.19f, 1.28f,-1.45f, -1.42f,-1.48f, -1.43f,1.3f);

    private static final BodyImage image = new BodyImage("data/Health & Ammo/ammo-rifle 32px.png", 2);

    public Ammo(World w) {
        super(w, shape);
        addImage(image);
    }
}
