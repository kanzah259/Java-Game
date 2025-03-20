package game;

import city.cs.engine.*;

public class Gem extends DynamicBody {

    private static final Shape shape = new PolygonShape(0.75f,1.98f, 1.98f,0.86f, 1.98f,-0.48f, 1.17f,-1.99f, -0.74f,-1.99f, -1.99f,-0.94f, -1.99f,0.6f, -1.04f,1.99f);

    private static final BodyImage image = new BodyImage("data/Gems/gem3.png", 2.0f);

    public Gem(World world) {
        super(world, shape);
        addImage(image);
    }
}
