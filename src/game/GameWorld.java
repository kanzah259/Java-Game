package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {

    private Fugitive fugitive;

    public GameWorld(){
        //2. populate it with bodies (ex: platforms, collectibles, characters)

        //make a ground platform
        Shape shape = new BoxShape(4000, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -12.5f));
        ground.addImage(new BodyImage("data/ground-platform-pink2.png"));

        // make a suspended platform
        Shape platformShape = new PolygonShape(-1.66f,0.27f, 1.78f,0.28f, 1.81f,-0.84f, 1.07f,-1.21f, -0.21f,-1.29f, -1.57f,-1.01f, -1.8f,-0.47f);
        StaticBody platform1 = new StaticBody(this, platformShape);
        platform1.setPosition(new Vec2(-8, -9f));
        platform1.addImage(new BodyImage("data/platform-sci-fi.png", 6));

        // another suspended platform
        StaticBody platform2 = new StaticBody(this, platformShape);
        platform2.setPosition(new Vec2(-17, -8f));
        platform2.addImage(new BodyImage("data/platform-sci-fi.png", 6));

        //make a character (with an overlaid image)

        fugitive = new Fugitive(this);
        fugitive.setPosition(new Vec2(4,-5));
        FugitiveCollisions pickup = new FugitiveCollisions(fugitive);
        fugitive.addCollisionListener(pickup);

        //make enemy (with an overlaid image)

        Enemy enemy = new Enemy(this);
        enemy.setPosition(new Vec2(-45,-5));

        //make CyberGuard (with an overlaid image)

        CyberGuard cyberGuard = new CyberGuard(this);
        cyberGuard.setPosition(new Vec2(-25,-5));

        //make Drone (with an overlaid image)

        Drone drone = new Drone(this);
        drone.setPosition(new Vec2(7,7));

        //make CyberBeetle (with an overlaid image)

        CyberBeetle cyberBeetle = new CyberBeetle(this);
        cyberBeetle.setPosition(new Vec2(7,-5));

        //add Gem
        Gem gem = new Gem(this);
        gem.putOn(platform1);

        //add Potion
        Potion potion = new Potion(this);
        potion.putOn(platform2);

        //add ammo
        Ammo ammo = new Ammo(this);
        ammo.putOn(platform1);

        //add Health Pack
        HealthPack healthPack = new HealthPack(this);
        healthPack.putOn(platform2);


        //quick way to add stuff
        new HealthPack(this).setPosition(new Vec2(-11,-8));
        new Ammo(this).setPosition(new Vec2(5,-3.5f));

    }

    public Fugitive getFugitive() {
        return fugitive;
    }
}
