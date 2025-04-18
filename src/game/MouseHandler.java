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

    private GameLevel level;
    private GameView view;

    public MouseHandler(GameLevel w, GameView v){
        level = w;
        view = v;
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {


        Shape boxShape = new BoxShape(1.5f,0.5f);
        StaticBody box = new StaticBody(level, boxShape);
        box.setFillColor(Color.WHITE);


//        Shape circleShape = new CircleShape(0.25f);
//        DynamicBody ball = new DynamicBody(level, circleShape);
//        ball.setFillColor(Color.BLUE);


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
        box.setPosition(worldPoint);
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
