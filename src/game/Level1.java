package game;

import city.cs.engine.BodyImage;
import city.cs.engine.PolygonShape;
import city.cs.engine.Shape;
import city.cs.engine.StaticBody;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;

public class Level1 extends GameLevel {

    private Image background;

    public Level1(Game game) {
        super(game);
        background = new ImageIcon("data/background_night_city.jpg").getImage();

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

        Shape purplePlatform = new PolygonShape(0.972f,-0.504f, 0.98f,-0.828f, -0.984f,-0.828f, -0.984f,-0.36f, 0.904f,-0.364f);
        StaticBody purplePlatform1 = new StaticBody(this, purplePlatform);
        purplePlatform1.setPosition(new Vec2(17.5f, -0.5f));
        purplePlatform1.addImage(new BodyImage("data/purple-platform.png", 6));

        StaticBody purplePlatform2 = new StaticBody(this, purplePlatform);
        purplePlatform2.setPosition(new Vec2(35.5f, -0.5f));
        purplePlatform2.addImage(new BodyImage("data/purple-platform.png", 6));


    }



    @Override
    public boolean isComplete() {
        return false;
    }

    @Override
    public Image getBackground() {
        return background;
    }
}
