package game;

import city.cs.engine.BodyImage;
import city.cs.engine.AttachedImage;
import city.cs.engine.World;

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

        boolean isPunching = true;
        if (code == KeyEvent.VK_P) {
            isPunching = true;
            fugitive.removeAllImages();
            fugitive.addImage(new BodyImage("data/3 Cyborg/punch_gif2.gif", 4));
        }


        if (code == KeyEvent.VK_A) {
            fugitive.startWalking(-5); //walk left
            fugitive.setFacingRight(false);
//            fugitive.removeAllImages();
//            fugitive.addImage(new BodyImage("data/3 Cyborg/idle0-reverse.png", 4));
        } else if (code == KeyEvent.VK_D) {
            fugitive.startWalking(5); //walk right
            fugitive.isFacingRight();
        } else if (code == KeyEvent.VK_2) {
            fugitive.startWalking(10); //run right
            fugitive.isFacingRight();
        } else if (code == KeyEvent.VK_1) {
            fugitive.startWalking(-10); //run left
            fugitive.setFacingRight(false);
//            fugitive.removeAllImages();
//            fugitive.addImage(new BodyImage("data/3 Cyborg/idle0-reverse.png", 4));
        } else if (code == KeyEvent.VK_W) {
            fugitive.jump(10); //jump
        } else if (code == KeyEvent.VK_Q) {
            fugitive.jump(15); //double jump
        } else if (code == KeyEvent.VK_P) {
            fugitive.removeAllImages();
            fugitive.addImage(new BodyImage("data/3 Cyborg/punch_gif2.gif", 4));
        } else if (code == KeyEvent.VK_F) {
            fugitive.shoot();
            //new Shooting(fugitive.getWorld()); //shoot
//        } else if (code == KeyEvent.VK_S) {
//            System.out.println("shooting works");
//        } else if (code == KeyEvent.VK_L) {
//            System.out.println("loading works");
//        }

        }

    }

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
        }
//            fugitive.stopWalking();

//            if (code == KeyEvent.VK_B) {
//                fugitive.addImage(new BodyImage("data/3 Cyborg/punch_gif2.gif", 4));
//            }

//            if (code == KeyEvent.VK_B) {
//                fugitive.removeAllImages();
//                fugitive.addImage(new BodyImage("data/Cyborg_idle_cut.png", 4));
//            }
        }

        public void updateFugitive(Fugitive fugitive) {
        this.fugitive = fugitive;
        }
    }



