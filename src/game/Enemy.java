package game;

import city.cs.engine.*;

public class Enemy extends Walker {

    private static final Shape enemyShape = new PolygonShape(-0.7f,0.94f, -0.34f,0.25f, -0.1f,-1.98f, -1.6f,-1.98f, -1.63f,-0.66f, -1.46f,0.53f, -1.08f,0.9f);

    private static final BodyImage enemyImage = new BodyImage("data/Punk_idle_cut.png", 4);

    public Enemy(World w) {
        super(w, enemyShape);
        addImage(enemyImage);
    }

    public Enemy(World w, Shape s){
        super(w, s);
    }


}
