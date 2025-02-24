package game;

import city.cs.engine.*;

public class Gem extends DynamicBody {

    private static final Shape shape = new CircleShape(1);

    private static final BodyImage image = new BodyImage("data/gem3.png", 2.0f);

    public Gem(World world) {
        super(world, shape);
        addImage(image);
    }
}
