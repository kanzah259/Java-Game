package game;

import city.cs.engine.*;

public class Portal extends DynamicBody {

    private static final Shape portalShape = new PolygonShape(0.068f,0.916f, 0.448f,0.444f, 0.392f,-0.756f, 0.072f,-0.916f, -0.272f,-0.776f, -0.512f,-0.332f, -0.328f,0.864f);

    private static final BodyImage image = new BodyImage("data/portal.png", 6);


    public Portal(World w) {
        super(w, portalShape);
        addImage(image);

    }
}
