package game;

import city.cs.engine.BoxShape;
import city.cs.engine.Shape;
import city.cs.engine.StaticBody;
import city.cs.engine.World;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {

    private Fugitive fugitive;

    public GameWorld(){
        //2. populate it with bodies (ex: platforms, collectibles, characters)

        //make a ground platform
        Shape shape = new BoxShape(30, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -11.5f));

        // make a suspended platform
        Shape platformShape = new BoxShape(3, 0.5f);
        StaticBody platform1 = new StaticBody(this, platformShape);
        platform1.setPosition(new Vec2(-8, -4f));

        //make a character (with an overlaid image)

        fugitive = new Fugitive(this);
        fugitive.setPosition(new Vec2(4,-5));
        FugitiveCollisions pickup = new FugitiveCollisions(fugitive);
        fugitive.addCollisionListener(pickup);

        //make enemy (with an overlaid image)

        Enemy enemy = new Enemy(this);
        enemy.setPosition(new Vec2(1,-5));

        //make CyberGuard (with an overlaid image)

        CyberGuard cyberGuard = new CyberGuard(this);
        cyberGuard.setPosition(new Vec2(2,-5));

        //make Drone (with an overlaid image)

        Drone drone = new Drone(this);
        drone.setPosition(new Vec2(7,-5));

        //make CyberBeetle (with an overlaid image)

        CyberBeetle cyberBeetle = new CyberBeetle(this);
        cyberBeetle.setPosition(new Vec2(7,-5));

        //add Gem
        Gem gem = new Gem(this);
        gem.putOn(platform1);

        //add Potion
        Potion potion = new Potion(this);
        potion.putOn(platform1);

    }


    public Fugitive getFugitive() {
        return fugitive;
    }
}
