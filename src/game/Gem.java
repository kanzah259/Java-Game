package game;

import city.cs.engine.*;

/**
 * The Gem class creates the gem image and makes it a dynamic body
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class Gem extends DynamicBody {

    /**
     * The shape of the Gem using the Polygon Editor
     */
    private static final Shape shape = new PolygonShape(0.75f,1.98f, 1.98f,0.86f, 1.98f,-0.48f, 1.17f,-1.99f, -0.74f,-1.99f, -1.99f,-0.94f, -1.99f,0.6f, -1.04f,1.99f);

    /**
     * The image and height of the Gem
     */
    private static final BodyImage image = new BodyImage("data/Gems/gem3.png", 2.0f);

    /**
     * Creates a gem collectible and adds the shape and image to it
     *
     * @param world the world where the gem is placed inside
     */
    public Gem(World world) {
        super(world, shape);
        addImage(image);
    }
}
