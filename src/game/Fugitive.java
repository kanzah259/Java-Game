package game;
//tools>generate javadoc - full marks for every single method commented get full marks
import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class Fugitive extends Walker implements StepListener {

    private static final Shape fugitiveShape = new PolygonShape(-0.42f, 1.0f, -0.12f, -1.98f, -1.53f, -2.0f, -1.87f, -0.52f, -1.21f, 0.97f);

    private static final BodyImage[] idle = {
            new BodyImage("data/3 Cyborg/idle0.png", 4),
            new BodyImage("data/3 Cyborg/idle1.png", 4),
            new BodyImage("data/3 Cyborg/idle2.png", 4),
            new BodyImage("data/3 Cyborg/idle3.png", 4),
    };

    private static final BodyImage[] hurt = {
            new BodyImage("data/3 Cyborg/hurt1.png", 4),
            new BodyImage("data/3 Cyborg/hurt2.png", 4),
    };

    private static final BodyImage[] punch = {
            new BodyImage("data/3 Cyborg/punch000.png", 4),
            new BodyImage("data/3 Cyborg/punch001.png", 4),
            new BodyImage("data/3 Cyborg/punch002.png", 4),
            new BodyImage("data/3 Cyborg/punch003.png", 4),
            new BodyImage("data/3 Cyborg/punch004.png", 4),
            new BodyImage("data/3 Cyborg/punch005.png", 4),
    }; // when do i punch?

    private static final BodyImage[] death = {
            new BodyImage("data/3 Cyborg/cyborgDeath000.png", 4),
            new BodyImage("data/3 Cyborg/cyborgDeath001.png", 4),
            new BodyImage("data/3 Cyborg/cyborgDeath002.png", 4),
            new BodyImage("data/3 Cyborg/cyborgDeath003.png", 4),
            new BodyImage("data/3 Cyborg/cyborgDeath004.png", 4),
            new BodyImage("data/3 Cyborg/cyborgDeath005.png", 4),
    };

    boolean isFacingRight = true;

    private int frameCount, idleCount;
    private int hurtCount;
    private int punchCount;
    private int deathCount;

    private int credits;
    private int lives;
    private int gems;
    private int ammo;


    public Fugitive(World w) { //this won't have any shape attached to it
        super(w, fugitiveShape); //calls methods of parents class
        addImage(idle[0]); //addImage is a method inside body
        addImage(hurt[0]);
        addImage(punch[0]);
        addImage(death[0]);
        credits = 0;
        lives = 3;
        gems = 0;
        ammo = 0;
        w.addStepListener(this);
        frameCount = 0;
        idleCount = 0;
        hurtCount = 0;
        punchCount = 0;
        deathCount = 0;
    }


    public int getCredits() {
        return credits;
    }


    public void setCredits(int credits) {
        this.credits = credits;
    }


    public int getLives() {
        return lives;
    }

    public void decreaseLives() {
        this.lives = --lives;

        if (lives == 0) {
            this.removeAllImages();
            addImage(death[++deathCount % 6]);
        }

        if (lives == -1) {
            System.exit(0);
        }
        this.removeAllImages();
        addImage(hurt[++hurtCount % 2]);

    }

    public void increaseLives() {
        this.lives++;
    }

    public int getAmmo() {
        return ammo;
    }

    public void setAmmo(int ammo) {
        this.ammo = ammo;
    }

//    public void setGems(int gems) {
//        this.gems = gems;
//    }

    public void shoot() {

        boolean projectileImpact = true;

        Shape projectileShape = new CircleShape(0.5f);
        BodyImage image = new BodyImage("data/shooting/Guns/1_1.png", 2);
        addImage(image);
        DynamicBody projectile = new DynamicBody(getWorld(), projectileShape);
        projectile.setFillColor(Color.pink);
        projectile.setGravityScale(0);

        projectile.addCollisionListener(new CollisionListener() {

            @Override
            public void collide(CollisionEvent collisionEvent) {
                if (projectileImpact) {
                    projectile.destroy();
                    collisionEvent.getOtherBody().destroy(); //destroy enemy upon contact
                } projectile.destroy(); //destroy projectile even if no contact
            }
        });
        projectile.setPosition(new Vec2(this.getPosition().x+3, this.getPosition().y+0.5f));
        //projectile.setBullet(true);
        projectile.setLinearVelocity(new Vec2(15, 0));
        if (!isFacingRight) {
            projectile.setLinearVelocity(new Vec2(-15, 0));
            projectile.setPosition(new Vec2(this.getPosition().x-3, this.getPosition().y-0.5f));
            BodyImage imageFlipped = new BodyImage("data/shooting/1_1-ezgif.com-reverse.png", 2);
            addImage(imageFlipped);
        }

    }

    @Override
    public void setPosition(Vec2 position) {
        super.setPosition(position);
    }


    @Override
    public void preStep(StepEvent stepEvent) {

        frameCount++;
        if (frameCount % 15 == 0) {
            if (isFacingRight) {
            this.removeAllImages();
            addImage(idle[++idleCount % 4]); }
            else {
                this.removeAllImages();
                AttachedImage sprite = addImage(idle[++idleCount % 4]);
                sprite.flipHorizontal();
            }

        }

    }

    @Override
    public void postStep(StepEvent stepEvent) {

    }


    public boolean isFacingRight() {
        return isFacingRight;
    }

    public void setFacingRight(boolean facingRight) {
        isFacingRight = facingRight;
        //isFacingRight = !isFacingRight ; //olga tried this to fix fugititive not turning right after it turns left
    }
}
