package game;

import city.cs.engine.*;

/**
 * The Ammo class creates the ammo image and makes it a dynamic body
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class Ammo extends DynamicBody {

    /**
     * The shape of the Ammo using the Polygon Editor
     */
    private static final Shape shape = new PolygonShape(1.1f,1.3f, 1.39f,0.19f, 1.28f,-1.45f, -1.42f,-1.48f, -1.43f,1.3f);

    /**
     * The image and height of the Ammo
     */
    private static final BodyImage image = new BodyImage("data/Health & Ammo/ammo-rifle 32px.png", 2);

    /**
     * Creates an ammo collectible and adds the shape and image to it
     *
     * @param w the world where the ammo is placed inside
     */
    public Ammo(World w) {
        super(w, shape);
        addImage(image);
    }
}
