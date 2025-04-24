package game;

import city.cs.engine.StepEvent;
import city.cs.engine.StepListener;
import city.cs.engine.UserView;
import city.cs.engine.World;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.ImageObserver;
import java.awt.image.ImageProducer;

/**
 * The view of the game
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class GameView extends UserView implements ActionListener, StepListener {

    /**
     * Makes an instance of game from Game class
     */
    private Game game;

    //private Image ground, background;

    //private ImageIcon musicIcon;

    /**
     * Makes an instance of Fugitive from Fugitive class
     */
    private Fugitive fugitive;

    /**
     * Tracks the time
     */
    private int timerCounter;


//    private int ammoCounter;

    /**
     * Constructs the view of the game
     *
     * @param world the world which the view is taken of
     * @param width the width of the view
     * @param height the height of the view
     * @param fugitive the fugitive that the view centres on during game play
     * @param game the game in which fugitive exists in
     */
    public GameView(GameLevel world, int width, int height, Fugitive fugitive, Game game) {
        super(world, width, height);

        this.fugitive = fugitive;
        this.fugitive = world.getFugitive();
        this.game = game;
        world.addStepListener(this);

        timerCounter = 350;
        Timer timer = new Timer(1000, this);
        timer.setInitialDelay(100);
        timer.start();

//        gemCounter = 0;
//        ammoCounter = 0;
    }

    /**
     * Paints the background with an image and sets the view on the background
     *
     * @param g the background image is drawn using Graphics2D
     */
    @Override
    protected void paintBackground(Graphics2D g) {

        Image backgroundImage = game.getLevel().getBackground();

        // Gets the dimensions of the current view
        int viewWidth = getWidth();
        int viewHeight = getHeight();

        // Draws the background scaled to fit the entire view
        g.drawImage(backgroundImage, 0, 0, viewWidth, viewHeight, this);

        //g.drawImage(game.getLevel().getBackground(), -120, -90, this);
        //g.drawImage(game.getLevel().getBackground(), (int) fugitive.getPosition().x, (int) fugitive.getPosition().y, this);
//        int width = background.getWidth(this);
//        g.drawImage(background, 0-(int)fugitive.getPosition().x, 0,  this);
//        g.drawImage(background, background.getWidth(this)-(int)fugitive.getPosition().x, 0, this);
//        g.drawImage(background, -1920-(int)fugitive.getPosition().x, 0, this);
    }

    /**
     * Paints the foreground of the game with writing
     * <p>
     * Draws credits, lives, timer, ammo and title of the game
     *
     * @param g the foreground writing is drawn using Graphics2D
     */
    @Override
    protected void paintForeground(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("cyberpunk", Font.BOLD, 20));
        g.drawString("Credits: " + fugitive.getCredits(), 60, 40);
        g.drawString("Lives: " + fugitive.getLives(), 60, 70);
        g.drawString("Timer: " + timerCounter, 850, 40);
        g.drawString("Ammo: " + fugitive.getAmmo(), 60, 100);
        g.drawString("Escape the Mega City!", (getWidth() / 2) - 60, 40);
    }

    /**
     * Decrements the timer and exits the game when the timer reaches 0 seconds
     *
     * @param e the timer is decremented until the game ends
     */
    public void actionPerformed(ActionEvent e) {
        timerCounter--;
        if (timerCounter <= 0) {
            System.exit(0);
        }
    }

    /**
     * Called immediately before each simulation step
     * <p>
     * View is centred around Fugitive's x and y position throughout game play
     *
     * @param stepEvent signals the start and end of a simulation step
     */
    @Override
    public void preStep(StepEvent stepEvent) {
        float y = this.getCentre().y;
        this.setCentre(new Vec2(fugitive.getPosition().x, y));

    }

    /**
     * Called immediately after each simulation step
     *
     * @param stepEvent signals the start and end of a simulation step
     */
    @Override
    public void postStep(StepEvent stepEvent) {

    }

    /**
     * Setter for Fugitive
     *
     * @param fugitive the setter for fugitive
     */
    public void setFugitive(Fugitive fugitive) {
        this.fugitive = fugitive;
    }

}


