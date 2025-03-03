package game;

import city.cs.engine.*;

public class Potion extends DynamicBody {

    private static final Shape shape = new BoxShape(1, 2);

    private static final BodyImage image = new BodyImage("data/potion.gif", 2.0f);

    public Potion(World world) {
        super(world, shape);
        addImage(image);
    }
}
