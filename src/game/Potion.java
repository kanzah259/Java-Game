package game;

import city.cs.engine.*;

/**
 * The Potion class creates the potion image and makes it a dynamic body
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class Potion extends DynamicBody {

    /**
     * The shape of the Potion using the Polygon Editor
     */
    private static final Shape shape = new PolygonShape(1.69f,1.99f, 1.65f,1.13f, 1.02f,-1.98f, -1.15f,-1.99f, -1.96f,-0.87f, -1.95f,0.66f, 0.33f,2.0f);

    /**
     * The image and height of the Potion
     */
    private static final BodyImage image = new BodyImage("data/potion.gif", 2.0f);

    /**
     * Creates a Potion collectible and adds the shape and image to it
     *
     * @param world the world where the potion is placed inside
     */
    public Potion(World world) {
        super(world, shape);
        addImage(image);
    }



}
