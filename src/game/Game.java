package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import javax.swing.*;

import java.awt.*;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * Your main game entry point
 */
public class Game {

    private FugitiveController controller;

    private GameView view;

    private GameLevel level;

    private SoundManager soundManager;

    private ControlPanel panel;

    private HighScoreHandler scoreHandler;


    /** Initialise a new Game. */
    public Game() {

        soundManager = new SoundManager();
        scoreHandler = new HighScoreHandler("scores.txt");

        //1. make an empty game world
       // GameWorld world = new GameWorld();
        level = new Level1(this);
        level.getLevelSound().play();


        //3. make a view to look into the game world
        view = new GameView(level, 1000, 600, level.getFugitive(), this);

        controller = new FugitiveController(level.getFugitive());
        GiveFocus fc = new GiveFocus();
        view.addMouseListener(fc);
        view.addKeyListener(controller);

        panel = new ControlPanel(this);

        //optional: draw a 1-metre grid over the view
        // view.setGridResolution(1);

        MouseHandler mouseHandler = new MouseHandler(level, view);
        view.addMouseListener(mouseHandler);

        //4. create a Java window (frame) and add the game
        //   view to it
        final JFrame frame = new JFrame("City Game");
        frame.add(view);
        frame.add(panel.getMainPanel(), BorderLayout.SOUTH);

        // enable the frame to quit the application
        // when the x button is pressed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        // don't let the frame be resized
        frame.setResizable(false);
        // size the frame to fit the world view
        frame.pack();
        // finally, make the frame visible
        frame.setVisible(true);

        //optional: uncomment this to make a debugging view
        JFrame debugView = new DebugViewer(level, 500, 500);

        // start our game world simulation!
        level.start();
    }

    public void goToNextLevel(){
//        if (level instanceof Level1){
//            level.stop();
//            ((Level1) level).getLevelSound().stop(); //to stop sound trnasitioning to next level
//            level = new Level2(this);
//
//            //level now refer to the new level
//            view.setWorld(level);
//            level.addStepListener(view);
//            controller.updateFugitive(level.getFugitive());
//            level.start();
//        }
        if (level instanceof Level1) {
            level.stop();
            ((Level1) level).getLevelSound().stop();
            level = new Level2(this);

            // Make a fresh fugitive and position them
            Fugitive newFugitive = new Fugitive(level);
            newFugitive.setPosition(new Vec2(0, -9)); // Start position for Level 2
            level.setFugitive(newFugitive);
            FugitiveCollisions pickup = new FugitiveCollisions(newFugitive, this);
            newFugitive.addCollisionListener(pickup);

            // Update view and controller to point to new fugitive
            view.setWorld(level);
            view.setFugitive(newFugitive);
            controller.updateFugitive(newFugitive);

            MouseHandler mouseHandler = new MouseHandler(level, view);
            view.addMouseListener(mouseHandler);
            level.addStepListener(view);
            level.start();
        }

        else if (level instanceof Level2){
//            level.stop();
//            ((Level2) level).getLevelSound().stop();
//            level = new Level3(this);
//
//            view.setWorld(level);
//            level.addStepListener(view);
//            controller.updateFugitive(level.getFugitive());
//            level.start();
            level.stop();
            ((Level2) level).getLevelSound().stop();
            level = new Level3(this);

            // Make a fresh fugitive and position them
            Fugitive newFugitive = new Fugitive(level);
            newFugitive.setPosition(new Vec2(0, -9)); // Start position for Level 2
            level.setFugitive(newFugitive);
            FugitiveCollisions pickup = new FugitiveCollisions(newFugitive, this);
            newFugitive.addCollisionListener(pickup);

            // Update view and controller to point to new fugitive
            view.setWorld(level);
            view.setFugitive(newFugitive);
            controller.updateFugitive(newFugitive);

            MouseHandler mouseHandler = new MouseHandler(level, view);
            view.addMouseListener(mouseHandler);
            level.addStepListener(view);
            level.start();
        }
        else if (level instanceof Level3) {
//            level.stop();
//            ((Level3) level).getLevelSound().stop();
//            level = new Level4(this);
//
//            view.setWorld(level);
//            level.addStepListener(view);
//            controller.updateFugitive(level.getFugitive());
//            level.start();
            level.stop();
            ((Level3) level).getLevelSound().stop();
            level = new Level4(this);

            // Make a fresh fugitive and position them
            Fugitive newFugitive = new Fugitive(level);
            newFugitive.setPosition(new Vec2(0, -9)); // Start position for Level 2
            level.setFugitive(newFugitive);
            FugitiveCollisions pickup = new FugitiveCollisions(newFugitive, this);
            newFugitive.addCollisionListener(pickup);

            // Update view and controller to point to new fugitive
            view.setWorld(level);
            view.setFugitive(newFugitive);
            controller.updateFugitive(newFugitive);

            MouseHandler mouseHandler = new MouseHandler(level, view);
            view.addMouseListener(mouseHandler);
            level.addStepListener(view);
            level.start();
        }
        else if (level instanceof Level4) {
//            level.stop();
//            ((Level4) level).getLevelSound().stop();
//            level = new Level5(this);
//
//            view.setWorld(level);
//            level.addStepListener(view);
//            controller.updateFugitive(level.getFugitive());
//            level.start();
            level.stop();
            ((Level4) level).getLevelSound().stop();
            level = new Level5(this);

            // Make a fresh fugitive and position them
            Fugitive newFugitive = new Fugitive(level);
            newFugitive.setPosition(new Vec2(0, -9)); // Start position for Level 2
            level.setFugitive(newFugitive);
            FugitiveCollisions pickup = new FugitiveCollisions(newFugitive, this);
            newFugitive.addCollisionListener(pickup);

            // Update view and controller to point to new fugitive
            view.setWorld(level);
            view.setFugitive(newFugitive);
            controller.updateFugitive(newFugitive);

            MouseHandler mouseHandler = new MouseHandler(level, view);
            view.addMouseListener(mouseHandler);
            level.addStepListener(view);
            level.start();
        }
        else if (level instanceof Level5){
            System.out.println("Well done! Game complete.");
            gameOver();
            System.exit(0);
        }

    }

    public void gameOver() {
        String playerName = JOptionPane.showInputDialog("Enter your name: ");
        try {
            scoreHandler.writeHighScore(playerName, getLevel().getFugitive().getCredits());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public FugitiveController getController() {
        return controller;
    }

    public GameView getView() {
        return view;
    }

    public GameLevel getLevel() {
        return level;
    }

    /** Run the game. */
    public static void main(String[] args) {

        new Game();
    }

    public SoundManager getSoundManager() {
        return soundManager;
    }

    public HighScoreHandler getScoreHandler() {
        return scoreHandler;
    }

}