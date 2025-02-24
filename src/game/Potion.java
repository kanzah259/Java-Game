package game;

import city.cs.engine.*;

public class Potion extends DynamicBody {

    private static final Shape shape = new CircleShape(1);

    private static final BodyImage image = new BodyImage("data/potion.gif", 2.0f);

    public Potion(World world) {
        super(world, shape);
        addImage(image);
    }
}
