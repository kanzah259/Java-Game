package game;

import city.cs.engine.BodyImage;
import city.cs.engine.AttachedImage;
import city.cs.engine.World;
import org.jbox2d.common.Vec2;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.*;
import java.sql.SQLOutput;



/**
 *
 * The FugitiveController class is for the main character in the game
 * <p>
 * It controls Fugitive movement and shooting upon key presses
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class FugitiveController implements KeyListener {

    /**
     * Makes a fugitive instance from the Fugitive class
     */
    private Fugitive fugitive;


    /**
     * Connects the FugitiveController with Fugitive
     *
     * @param fugitive links fugitive to the controls
     */
    public FugitiveController(Fugitive fugitive) {
        this.fugitive = fugitive;
    }

    /**
     *
     * @param e handles keystroke events when a key is typed
     */
    @Override
    public void keyTyped(KeyEvent e) {

    }

    /**
     * Initialises code so it contains the key code of any key pressed
     * <p>
     * Contains walking, running, jumping and shooting capabilities with conditions
     *
     * @param e handles keystroke events when a key is pressed
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        // other key commands omitted


        if (code == KeyEvent.VK_A) {
            fugitive.startWalking(-5); //walk left
            fugitive.setFacingRight(false);
        } else if (code == KeyEvent.VK_D) {
            fugitive.startWalking(5); //walk right
            fugitive.setFacingRight(true);
        } else if (code == KeyEvent.VK_2) {
            fugitive.startWalking(10); //run right
            fugitive.setFacingRight(true);
        } else if (code == KeyEvent.VK_1) {
            fugitive.startWalking(-10); //run left
            fugitive.setFacingRight(false);
        } else if (code == KeyEvent.VK_W) {
            fugitive.jump(10); //jump
        } else if (code == KeyEvent.VK_Q) {
            fugitive.jump(15); //double jump
        } else if (code == KeyEvent.VK_F) { // Fire
            fugitive.shoot();
        } else if (code == KeyEvent.VK_L) { // Launch Rocket Launcher
            if (fugitive.getAmmo() > 0) {
                fugitive.launcher();
                fugitive.decreaseAmmo();
            }
        }

    }

    /**
     * Initialises code so it contains the key code of any key pressed
     * <p>
     * Stops Fugitive from walking, running, and jumping when the keys are released by the Player
     *
     * @param e handles keystroke events when a key is released
     */
    @Override
    public void keyReleased(KeyEvent e) {

        int code = e.getKeyCode();
        // other key commands omitted
        if (code == KeyEvent.VK_1) {
            fugitive.stopWalking();
            } else if (code == KeyEvent.VK_D) {
                fugitive.stopWalking();
            } else if (code == KeyEvent.VK_A) {
                fugitive.stopWalking();
            } else if (code == KeyEvent.VK_2) {
                fugitive.stopWalking();
        }

        }


    /**
     *
     * @param fugitive is updated from the state it was previously in when transitioning to a different level
     */
        public void updateFugitive(Fugitive fugitive) {
        this.fugitive = fugitive;
        }
    }



