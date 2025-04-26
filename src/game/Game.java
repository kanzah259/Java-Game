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
 * The main game entry point
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class Game {

    /**
     * Makes an instance of the controller from FugitiveController class
     */
    private FugitiveController controller;

    /**
     * Makes an instance of the view from GameView class
     */
    private GameView view;

    /**
     * Makes an instance of level from GameLevel class
     */
    private GameLevel level;

    /**
     * Makes an instance of the sound manager from soundManager class
     */
    private SoundManager soundManager;

    /**
     * Makes an instance of the panel from ControlPanel class
     */
    private ControlPanel panel;

    /**
     * Makes an instance of the score handler from HighScoreHandler class
     */
    private HighScoreHandler scoreHandler;


    /** Initialise a new Game. */
    public Game() {

        soundManager = new SoundManager();
        scoreHandler = new HighScoreHandler("scores.txt");

        // makes an empty game world
        level = new Level1(this);
        level.getLevelSound().play();


        /**
         * Makes a view of the game to look into the game world
         *
         * @param  level makes a view in each level
         */
        view = new GameView(level, 1000, 600, level.getFugitive(), this);

        // adds mouselistener, keylistener to the view
        controller = new FugitiveController(level.getFugitive());
        GiveFocus fc = new GiveFocus();
        view.addMouseListener(fc);
        view.addKeyListener(controller);

        panel = new ControlPanel(this);

        MouseHandler mouseHandler = new MouseHandler(level, view);
        view.addMouseListener(mouseHandler);

        // creates a Java window (frame) and add the game view to it
        final JFrame frame = new JFrame("Cyberpunk Fugitive");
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
        //JFrame debugView = new DebugViewer(level, 500, 500);

        // start our game world simulation!
        level.start();
    }

    /**
     * Responsible for transitioning between each level and creating a new fugitive for each of the five levels
     *<p>
     * Stops the sound track of the current level and starts the next level's sound track
     * Makes a new fugitive and positions it in the level
     * Updates the view and controller so fugitive remains in the centre of the view
     */
    public void goToNextLevel(){
        if (level instanceof Level1) {
            level.stop();
            ((Level1) level).getLevelSound().stop();
            level = new Level2(this);

            Fugitive newFugitive = new Fugitive(level);
            newFugitive.setPosition(new Vec2(0, -9)); // Start position for Level 2
            level.setFugitive(newFugitive);
            FugitiveCollisions pickup = new FugitiveCollisions(newFugitive, this);
            newFugitive.addCollisionListener(pickup);

            view.setWorld(level);
            view.setFugitive(newFugitive);
            controller.updateFugitive(newFugitive);

            MouseHandler mouseHandler = new MouseHandler(level, view);
            view.addMouseListener(mouseHandler);
            level.addStepListener(view);
            level.start();
        }

        else if (level instanceof Level2){

            level.stop();
            ((Level2) level).getLevelSound().stop();
            level = new Level3(this);

            Fugitive newFugitive = new Fugitive(level);
            newFugitive.setPosition(new Vec2(0, -9)); // Start position for Level 2
            level.setFugitive(newFugitive);
            FugitiveCollisions pickup = new FugitiveCollisions(newFugitive, this);
            newFugitive.addCollisionListener(pickup);

            view.setWorld(level);
            view.setFugitive(newFugitive);
            controller.updateFugitive(newFugitive);

            MouseHandler mouseHandler = new MouseHandler(level, view);
            view.addMouseListener(mouseHandler);
            level.addStepListener(view);
            level.start();
        }
        else if (level instanceof Level3) {

            level.stop();
            ((Level3) level).getLevelSound().stop();
            level = new Level4(this);

            Fugitive newFugitive = new Fugitive(level);
            newFugitive.setPosition(new Vec2(0, -9)); // Start position for Level 2
            level.setFugitive(newFugitive);
            FugitiveCollisions pickup = new FugitiveCollisions(newFugitive, this);
            newFugitive.addCollisionListener(pickup);

            view.setWorld(level);
            view.setFugitive(newFugitive);
            controller.updateFugitive(newFugitive);

            MouseHandler mouseHandler = new MouseHandler(level, view);
            view.addMouseListener(mouseHandler);
            level.addStepListener(view);
            level.start();
        }
        else if (level instanceof Level4) {

            level.stop();
            ((Level4) level).getLevelSound().stop();
            level = new Level5(this);

            Fugitive newFugitive = new Fugitive(level);
            newFugitive.setPosition(new Vec2(0, -9)); // Start position for Level 2
            level.setFugitive(newFugitive);
            FugitiveCollisions pickup = new FugitiveCollisions(newFugitive, this);
            newFugitive.addCollisionListener(pickup);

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

    /**
     * Makes a window pop up after the game is over prompting the user to enter their name
     *<p>
     * Saves the player name, level and number of credits they scored
     * Method contains exception handling to deal with bugs
     */
    public void gameOver() {
        String playerName = JOptionPane.showInputDialog("Enter your name: ");
        try {
            scoreHandler.writeHighScore(playerName, getLevel().getFugitive().getCredits());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Returns the controller from FugitiveController class
     *
     * @return the controller from FugitiveController class
     */
    public FugitiveController getController() {
        return controller;
    }

    /**
     * Returns the view from GameView class
     *
     * @return the view from GameView class
     */
    public GameView getView() {
        return view;
    }

    /**
     * Returns the level from GameLevel class
     *
     * @return the current level
     */
    public GameLevel getLevel() {
        return level;
    }

    /**
     * Runs the game
     *
     * @param args the name of the string
     */
    public static void main(String[] args) {
        new Game();
    }

    /**
     * Returns the sound manager from SoundManager class
     *
     * @return the sound manager
     */
    public SoundManager getSoundManager() {
        return soundManager;
    }

    /**
     * Returns the score handler from HighScoreHandler class
     *
     * @return the high score handler
     */
    public HighScoreHandler getScoreHandler() {
        return scoreHandler;
    }

}

