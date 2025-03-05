package game;

import city.cs.engine.*;

public class HealthPack extends DynamicBody {

    private static final Shape shape = new PolygonShape(1.34f,1.29f, 1.4f,-1.3f, -1.36f,-1.32f, -1.42f,1.34f);

    private static final BodyImage image = new BodyImage("data/Health & Ammo/health-green 32px.png", 2);

    public HealthPack(World w) {
        super(w, shape);
        addImage(image);
    }
}
