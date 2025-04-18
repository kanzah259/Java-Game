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

public class GameView extends UserView implements ActionListener, StepListener {

    private Game game;

    private Image ground, background;

    private ImageIcon musicIcon;

    private Fugitive fugitive;

    private int timerCounter;
    //    private int gemCounter;
    private int ammoCounter;

    public GameView(GameLevel world, int width, int height, Fugitive fugitive, Game game) {
        super(world, width, height);

        //musicIcon = new ImageIcon("data/music-icon/music-icon-red.png");
        //musicIcon.getIconHeight();

        this.fugitive = fugitive;
        this.fugitive = world.getFugitive();
        this.game = game;
        world.addStepListener(this);

        timerCounter = 120;
        Timer timer = new Timer(1000, this);
        timer.setInitialDelay(100);
        timer.start();

//        gemCounter = 0;
        ammoCounter = 0;
    }


    @Override
    //this will warn you if paintBackground method is actually in the superclass, if it's not then it will throw an error
    protected void paintBackground(Graphics2D g) {

        Image backgroundImage = game.getLevel().getBackground();

        // Get the dimensions of the current view
        int viewWidth = getWidth();
        int viewHeight = getHeight();

        // Draw the background scaled to fit the entire view
        g.drawImage(backgroundImage, 0, 0, viewWidth, viewHeight, this);

        //g.drawImage(game.getLevel().getBackground(), -120, -90, this);
        //g.drawImage(game.getLevel().getBackground(), (int) fugitive.getPosition().x, (int) fugitive.getPosition().y, this);
//        int width = background.getWidth(this);
//        g.drawImage(background, 0-(int)fugitive.getPosition().x, 0,  this);
//        g.drawImage(background, background.getWidth(this)-(int)fugitive.getPosition().x, 0, this);
//        g.drawImage(background, -1920-(int)fugitive.getPosition().x, 0, this);
    }

    @Override
    protected void paintForeground(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("cyberpunk", Font.BOLD, 20));
        g.drawString("Credits: " + fugitive.getCredits(), 60, 40);
        g.drawString("Lives: " + fugitive.getLives(), 60, 70);
        g.drawString("Timer: " + timerCounter, 850, 40);
//        g.drawString("Gems: "+gemCounter, 60, 100);
        g.drawString("Ammo: " + fugitive.getAmmo(), 60, 100);
        g.drawString("Escape the Mega City!", (getWidth() / 2) - 60, 40);
        //g.drawImage(musicIcon.getImage(), 70, 30, this);
    }

    public void actionPerformed(ActionEvent e) {
        timerCounter--;
        if (timerCounter <= 0) {
            System.exit(0);
        }
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        float y = this.getCentre().y;
        this.setCentre(new Vec2(fugitive.getPosition().x, y));

    }

    @Override
    public void postStep(StepEvent stepEvent) {

    }

    public void setFugitive(Fugitive fugitive) {
        this.fugitive = fugitive;
    }


}


