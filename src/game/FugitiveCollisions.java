package game;

import city.cs.engine.CollisionEvent;
import city.cs.engine.CollisionListener;

import java.awt.*;

public class FugitiveCollisions implements CollisionListener {

    private Game game;
    private Fugitive fugitive;

    public FugitiveCollisions(Fugitive fugitive, Game game) {
        this.fugitive = fugitive;
        this.game = game;
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Gem) {
            fugitive.setCredits(fugitive.getCredits() + 1);
            game.getSoundManager().getCollectSound().play();
            e.getOtherBody().destroy();
        } else if (e.getOtherBody() instanceof Potion) {
            fugitive.decreaseLives();
            e.getOtherBody().destroy();
        } else if (e.getOtherBody() instanceof Enemy || e.getOtherBody() instanceof CyberGuard || e.getOtherBody() instanceof Drone || e.getOtherBody() instanceof CyberBeetle) {
            fugitive.decreaseLives();
        } else if (e.getOtherBody() instanceof Ammo) {
            fugitive.setAmmo(fugitive.getAmmo() + 1);
            e.getOtherBody().destroy();
        } else if (e.getOtherBody() instanceof HealthPack) { //change to key collectible or something else
            game.goToNextLevel();
            game.getSoundManager().getTransitionSound().play();
        } else if (e.getOtherBody() instanceof HealthPack) {
            fugitive.increaseLives();
            e.getOtherBody().destroy();
        }
    }
    }

