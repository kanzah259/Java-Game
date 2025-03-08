package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import game.GameView;
import game.GameWorld;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MouseHandler implements MouseListener {

    private GameWorld world;
    private GameView view;

    public MouseHandler(GameWorld w, GameView v){
        world = w;
        view = v;
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        //create a round ball object
        Shape circleShape = new CircleShape(0.25f);
        DynamicBody ball = new DynamicBody(world, circleShape);
        ball.setFillColor(Color.BLUE);

//        Shape confettiShape = new CircleShape(0.5f);
//        DynamicBody confetti = new DynamicBody(world, confettiShape);
//        confetti.setPosition(new Vec2(-0.5f, -0.5f));
//        confetti.addImage(new BodyImage("data/one-confetti.png", 2));
//        confetti.setGravityScale(0);

//get the coordinates of the mouse click - these are in
//pixels (the location in the window where the click happened)
        Point mousePoint = e.getPoint();

//the ball though needs to be added at *world* coordinates which
//are in meters. So, we transform mouse coordinates into
//world coordinates using a method provided by the view class:
        Vec2 worldPoint = view.viewToWorld(mousePoint);
        ball.setPosition(worldPoint);
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
