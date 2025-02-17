package game;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class FugitiveController implements KeyListener {

    private Fugitive fugitive;

    public FugitiveController(Fugitive fugitive) {
        this.fugitive = fugitive;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        // other key commands omitted
        if (code == KeyEvent.VK_1) {
            fugitive.startWalking(-5);
        } else if (code == KeyEvent.VK_2) {
            fugitive.startWalking(5);
        }
    }


    @Override
    public void keyReleased(KeyEvent e) {

    }
}
