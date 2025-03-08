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
        platform1.setPosition(new Vec2(10, -9f));
        platform1.addImage(new BodyImage("data/platform-sci-fi.png", 6));

        // another suspended platform

        Shape portalShape = new PolygonShape(0.068f,0.916f, 0.448f,0.444f, 0.392f,-0.756f, 0.072f,-0.916f, -0.272f,-0.776f, -0.512f,-0.332f, -0.328f,0.864f);
        StaticBody portal1 = new StaticBody(this, portalShape);
        portal1.setPosition(new Vec2(-10f, -8));
        portal1.addImage(new BodyImage("data/portal.png", 6));

        StaticBody portal2 = new StaticBody(this, portalShape);
        portal2.setPosition(new Vec2(100f, -8));
        portal2.addImage(new BodyImage("data/portal.png", 6));

//        StaticBody platform2 = new StaticBody(this, platformShape);
//        platform2.setPosition(new Vec2(18, -8f));
//        platform2.addImage(new BodyImage("data/platform-sci-fi.png", 6));

        Shape purplePlatform = new PolygonShape(0.972f,-0.504f, 0.98f,-0.828f, -0.984f,-0.828f, -0.984f,-0.36f, 0.904f,-0.364f);
        StaticBody purplePlatform1 = new StaticBody(this, purplePlatform);
        purplePlatform1.setPosition(new Vec2(17.5f, -0.5f));
        purplePlatform1.addImage(new BodyImage("data/purple-platform.png", 6));

        StaticBody purplePlatform2 = new StaticBody(this, purplePlatform);
        purplePlatform2.setPosition(new Vec2(35.5f, -0.5f));
        purplePlatform2.addImage(new BodyImage("data/purple-platform.png", 6));


        //make a character (with an overlaid image)

        fugitive = new Fugitive(this);
        fugitive.setPosition(new Vec2(4,-5));
        FugitiveCollisions pickup = new FugitiveCollisions(fugitive);
        fugitive.addCollisionListener(pickup);

        //make enemy (with an overlaid image)

        Enemy enemy = new Enemy(this);
        enemy.setPosition(new Vec2(33,-5));


        Enemy enemy2 = new Enemy(this);
        enemy2.setPosition(new Vec2(55,-5));

        if (fugitive.getLives()==1) {
            enemy2.setPosition(new Vec2(17, -5));
        }

        //make CyberGuard (with an overlaid image)

        CyberGuard cyberGuard = new CyberGuard(this);
        cyberGuard.setPosition(new Vec2(65,-5));

        if (fugitive.getAmmo()==2) {
            CyberGuard cyberGuard2 = new CyberGuard(this);
            cyberGuard2.setPosition(new Vec2(19,-5));
        }

        CyberGuard cyberGuard3 = new CyberGuard(this);
        cyberGuard3.setPosition(new Vec2(27,-5));

        //make Drone (with an overlaid image)

        Drone drone = new Drone(this);
        drone.setPosition(new Vec2(20,7));

        //make CyberBeetle (with an overlaid image)

        CyberBeetle cyberBeetle = new CyberBeetle(this);
        cyberBeetle.setPosition(new Vec2(70,-5));

        //add Gem
        Gem gem = new Gem(this);
        gem.putOn(platform1);

        //add Potion
        Potion potion = new Potion(this);
        potion.setPosition(new Vec2(40, -5));

        //add ammo
        Ammo ammo = new Ammo(this);
        ammo.putOn(purplePlatform1);

        //add Health Pack
        HealthPack healthPack = new HealthPack(this);
        healthPack.putOn(purplePlatform2);


        //add more collectibles
        new HealthPack(this).setPosition(new Vec2(57,-8));
        new Ammo(this).setPosition(new Vec2(42,-3.5f));

    }

    public Fugitive getFugitive() {
        return fugitive;
    }
}
