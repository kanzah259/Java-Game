package game;

import city.cs.engine.*;

/**
 * The Portal class creates the portal image and makes it a dynamic body
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class Portal extends DynamicBody {

    /**
     * The shape of the Portal using the Polygon Editor
     */
    private static final Shape portalShape = new PolygonShape(0.068f,0.916f, 0.448f,0.444f, 0.392f,-0.756f, 0.072f,-0.916f, -0.272f,-0.776f, -0.512f,-0.332f, -0.328f,0.864f);

    /**
     * The image and height of the Portal
     */
    private static final BodyImage image = new BodyImage("data/portal.png", 6);

    /**
     * Creates a Portal collectible and adds the shape and image to it
     *
     * @param w the world where the potion is placed inside
     */
    public Portal(World w) {
        super(w, portalShape);
        addImage(image);

    }
}
