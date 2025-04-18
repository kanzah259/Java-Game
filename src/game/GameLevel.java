package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;

public abstract class GameLevel extends World {

    private Fugitive fugitive;

    protected Game game;


    public GameLevel(Game game) {
        super(); //as we extend from the world so call super constructor
        this.game = game;

        //make a ground platform
        Shape shape = new BoxShape(4000, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -12.5f));
        ground.addImage(new BodyImage("data/grass.png", 20));
        ground.setClipped(true);
        //make a character (with an overlaid image)

//        fugitive = new Fugitive(this);
//        fugitive.setPosition(new Vec2(4,-5));
//        FugitiveCollisions pickup = new FugitiveCollisions(fugitive, game);
//        fugitive.addCollisionListener(pickup);

        Portal portal = new Portal(this);
        portal.setPosition(new Vec2(100f, -8f));
        portal.setGravityScale(0);



    }

            public Fugitive getFugitive() {
            return fugitive;
        }

    public abstract boolean isComplete();

    public abstract Image getBackground();

    public abstract SoundClip getLevelSound();

    public abstract String getLevelName();

    public void setFugitive(Fugitive fugitive) {
        this.fugitive = fugitive;
    }

    public Game getGame() {
        return game;
    }



}
