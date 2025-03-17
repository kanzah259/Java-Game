package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import javax.swing.JFrame;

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


    /** Initialise a new Game. */
    public Game() {

        soundManager = new SoundManager();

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
        if (level instanceof Level1){
            level.stop();
            ((Level1) level).getLevelSound().stop(); //to stop sound trnasitioning to next level
            level = new Level2(this);
            //level now refer to the new level
            view.setWorld(level);
            controller.updateFugitive(level.getFugitive());
            level.start();
        }
        else if (level instanceof Level2){
            System.out.println("Well done! Game complete.");
            System.exit(0);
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
}