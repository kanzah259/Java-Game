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

public class GameView extends UserView implements ActionListener, StepListener {

    private Image background, ground;

    private Fugitive fugitive;

    private int timerCounter;
    private int gemCounter;
    private int ammoCounter;

    public GameView(GameWorld world, int width, int height, Fugitive fugitive) {
        super(world, width, height);
        background = new ImageIcon("data/background_night_city.jpg").getImage();
        ground = new ImageIcon("data/ground-platform-pink2.png").getImage();
//        this.fugitive = fugitive;
        this.fugitive = world.getFugitive();
        world.addStepListener(this);

        timerCounter = 1000;
        Timer timer = new Timer(1000, this);
        timer.setInitialDelay(100);
        timer.start();

//        gemCounter = 0;
//        ammoCounter = 0;
    }


    @Override //this will warn you if paintBackground method is actually in the superclass, if it's not then it will throw an error
    protected void paintBackground(Graphics2D g) {
        g.drawImage(background, 0-(int)fugitive.getPosition().x, 0,  this); //i can remove getWidth() and getHeight() from here and I think it is the same = g.drawImage(background, 0-(int)fugitive.getPosition().x, getWidth(), getHieght(), 0,  this);
        g.drawImage(background, background.getWidth(this), 0, this);
        g.drawImage(background, (2*background.getWidth(this)), 0, this);
        g.drawImage(background, (3*background.getWidth(this)), 0, this);
        g.drawImage(background, (4*background.getWidth(this)), 0, this);
        g.drawImage(background, (background.getWidth(this)), 0, this);
        g.drawImage(background, (2-background.getWidth(this)), 0, this);
        g.drawImage(background, (-3*background.getWidth(this)), 0, this);
        g.drawImage(background, (-4*background.getWidth(this)), 0, this);
        g.drawImage(ground, 0, 0, getWidth(), getHeight(), this);
        //Keep drawing background until it covers the whole screen, problem here is it only keeps covering the right of the screen and not the left hand side
    }

    @Override
    protected void paintForeground(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("cyberpunk", Font.BOLD, 20));
        g.drawString("Credits: "+fugitive.getCredits(), 60, 40);
        g.drawString("Lives: "+fugitive.getLives(), 60, 70);
        g.drawString("Timer: "+timerCounter, 850, 40);
        g.drawString("Gems: "+gemCounter, 60, 100);
        g.drawString("Ammo: "+fugitive.getAmmo(), 60, 130);
        g.drawString("Escape the Mega City!", (getWidth()/2), 40 );
    }

    public void actionPerformed(ActionEvent e) {
        timerCounter--;
        if(timerCounter <= 0) {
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
}
