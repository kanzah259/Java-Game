package game;

import city.cs.engine.*;

public class Enemy extends DynamicBody {

    private static final Shape enemyShape = new BoxShape(1, 2);

    private static final BodyImage enemyImage = new BodyImage("data/2 Punk/Punk_idle.png", 4);

    public Enemy(World w) {
        super(w, enemyShape);
        addImage(enemyImage);
    }

    public Enemy(World w, Shape s){
        super(w, s);
    }

}
