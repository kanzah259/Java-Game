package game;

import city.cs.engine.*;

public class Potion extends DynamicBody {

    private static final Shape shape = new PolygonShape(1.69f,1.99f, 1.65f,1.13f, 1.02f,-1.98f, -1.15f,-1.99f, -1.96f,-0.87f, -1.95f,0.66f, 0.33f,2.0f);

    private static final BodyImage image = new BodyImage("data/potion.gif", 2.0f);

    public Potion(World world) {
        super(world, shape);
        addImage(image);
    }



}
