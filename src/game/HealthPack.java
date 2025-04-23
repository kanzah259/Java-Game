package game;

import city.cs.engine.*;

/**
 * The HealthPack class creates the healthPack image and makes it a dynamic body
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class HealthPack extends DynamicBody {

    /**
     * The shape of the HealthPack using the Polygon Editor
     */
    private static final Shape shape = new PolygonShape(1.34f,1.29f, 1.4f,-1.3f, -1.36f,-1.32f, -1.42f,1.34f);

    /**
     * The image and height of the HealthPack
     */
    private static final BodyImage image = new BodyImage("data/Health & Ammo/health-green 32px.png", 2);

    /**
     * Creates a HealthPack collectible and adds the shape and image to it
     *
     * @param w the world where the healthPack is placed inside
     */
    public HealthPack(World w) {
        super(w, shape);
        addImage(image);
    }
}
