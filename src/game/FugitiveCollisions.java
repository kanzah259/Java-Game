package game;

import city.cs.engine.CollisionEvent;
import city.cs.engine.CollisionListener;

import java.awt.*;

/**
 *
 * The FugitiveCollisions class handles any collision events with Fugitive
 * <p>
 * It updates credits, lives, and ammo accordingly to collisions made during game play
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class FugitiveCollisions implements CollisionListener {

    /**
     * Makes an instance of game field from Game class
     */
    private Game game;

    /**
     * Makes an instance of Fugitive from Fugitive class
     */
    private Fugitive fugitive;

    /**
     * Handles fugitive collisions in the game
     *
     * @param fugitive ensures collisions are involving fugitive
     * @param game the game in which fugitive exists in
     */
    public FugitiveCollisions(Fugitive fugitive, Game game) {
        this.fugitive = fugitive;
        this.game = game;
    }

    /**
     * Handles fugitive collisions in the game
     * Ammo, credits, and lives are increased/decreased based on collisions
     *
     * @param e handles collisions made with other bodies
     */
    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Gem) {
            fugitive.setCredits(fugitive.getCredits() + 1);
            game.getSoundManager().getCollectSound().play();
            e.getOtherBody().destroy();
        } else if (e.getOtherBody() instanceof Potion) {
            fugitive.decreaseLives();
            e.getOtherBody().destroy();
        } else if (e.getOtherBody() instanceof Enemy) {
            fugitive.decreaseLives();
        } else if (e.getOtherBody() instanceof Ammo) {
            fugitive.setAmmo(fugitive.getAmmo() + 1);
            e.getOtherBody().destroy();
        } else if (e.getOtherBody() instanceof Portal) { //change to key collectible or something else
            game.goToNextLevel();
            game.getSoundManager().getTransitionSound().play();
        } else if (e.getOtherBody() instanceof HealthPack) {
            fugitive.increaseLives();
            e.getOtherBody().destroy();
        }
    }
    }

