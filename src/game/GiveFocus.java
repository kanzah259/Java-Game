package game;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 *
 * The GiveFocus class extends MouseAdapter to handle mouse events
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class GiveFocus extends MouseAdapter {

    /**
     * Handles mouse events when the mouse is entered
     *
     * @param e handles mouse event components
     */
    @Override
    public void mouseEntered(MouseEvent e)
    {
        e.getComponent().requestFocus();
    }
}