package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;

/**
 *
 * The GameLevel class handles the loading of each level and contains features that are implemented across all levels collectively
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public abstract class GameLevel extends World {

    /**
     * Makes an instance of Fugitive from Fugitive class
     */
    private Fugitive fugitive;

    /**
     * Makes an instance of game field from Game class
     */
    protected Game game;


    /**
     * Constructs the ground and portal in each level
     *
     * @param game the game in which fugitive exists in
     */
    public GameLevel(Game game) {
        super(); //as we extend from the world so call super constructor
        this.game = game;

        //makes a ground platform
        Shape shape = new BoxShape(4000, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -12.5f));
        for (int i = -4000; i <= 4000; i += 20) { //adds a new ground image every 20 units along the x axis
            ground.addImage(new BodyImage("data/grass.png", 20)).setOffset(new Vec2(i, 0));
        }
        ground.setClipped(true);

        //makes a portal in each level used to transition to the next level
        Portal portal = new Portal(this);
        portal.setPosition(new Vec2(100f, -8f));
        portal.setGravityScale(0);
    }

    /**
     * Receives Fugitive from the Fugitive class
     */
    public Fugitive getFugitive() {
        return fugitive;
    }

    /**
     * Makes an abtract boolean that is used in all level classes
     */
    public abstract boolean isComplete();

    /**
     * Makes an abstract method to get backgrounds from child classes
     */
    public abstract Image getBackground();

    /**
     * Makes an abstract method to get sound clips from all child classes
     */
    public abstract SoundClip getLevelSound();

    /**
     * Makes an abstract method to get level names from all child classes
     */
    public abstract String getLevelName();

    /**
     * Sets fugitive in each game level
     *
     * @param fugitive is set in each level
     */
    public void setFugitive(Fugitive fugitive) {
        this.fugitive = fugitive;
    }

    /**
     * Gets the game constructor from the Game class
     *
     * @return the game from Game
     */
    public Game getGame() {
        return game;
    }

}
