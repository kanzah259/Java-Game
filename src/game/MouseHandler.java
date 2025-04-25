package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import game.GameView;

import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/**
 *
 * The MouseHandler class handles all mouse interactions during game play
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class MouseHandler implements MouseListener {

    /**
     * Instance of level from GameLevel class
     */
    private GameLevel level;

    /**
     * Instance of view from GameView class
     */
    private GameView view;

    /**
     * Creates a MouseHandler to function in the world
     *
     * @param w the world where the mousehandler functions in
     * @param v the view which the mousehandler interacts with
     */
    public MouseHandler(GameLevel w, GameView v){
        level = w;
        view = v;
    }

    /**
     * A mouseClicked event that functions when the mouse is clicked
     *
     * @param e the name of the mouseEvent action
     */
    @Override
    public void mouseClicked(MouseEvent e) {

    }

    /**
     * A mousePressed event that makes a green platform when the mouse is pressed
     *
     * @param e the name of the mouseEvent action
     */
    @Override
    public void mousePressed(MouseEvent e) {

        Shape boxShape = new BoxShape(1.5f,0.5f);
        StaticBody box = new StaticBody(level, boxShape);
        box.setFillColor(Color.GREEN);

//get the coordinates of the mouse click - these are in
//pixels (the location in the window where the click happened)
        Point mousePoint = e.getPoint();

//the ball though needs to be added at *world* coordinates which
//are in meters. So, we transform mouse coordinates into
//world coordinates using a method provided by the view class:
        Vec2 worldPoint = view.viewToWorld(mousePoint);
        box.setPosition(worldPoint);
    }

    /**
     * A mouseReleased event that functions when the mouse is released
     *
     * @param e the name of the mouseEvent action
     */
    @Override
    public void mouseReleased(MouseEvent e) {

    }

    /**
     * A mouseEntered event that functions when the mouse is entered
     *
     * @param e the name of the mouseEvent action
     */
    @Override
    public void mouseEntered(MouseEvent e) {

    }

    /**
     * A mouseExited event that functions when the mouse is exited
     *
     * @param e the name of the mouseEvent action
     */
    @Override
    public void mouseExited(MouseEvent e) {

    }
}
