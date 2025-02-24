package game;

import city.cs.engine.UserView;
import city.cs.engine.World;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameView extends UserView implements ActionListener {

    private Image background;

    private Fugitive fugitive;

    private int timerCounter;

    public GameView(GameWorld world, int width, int height, Fugitive fugitive) {
        super(world, width, height);
        background = new ImageIcon("data/rooftop-view-of-night-cityscape.jpg").getImage();
        this.fugitive = fugitive;

        timerCounter = 100;
        Timer timer = new Timer(1000, this);
        timer.setInitialDelay(100);
        timer.start();
    }



    @Override //this will warn you if paintBackground method is actually in the superclass, if it's not then it will throw an error
    protected void paintBackground(Graphics2D g) {
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }

    @Override
    protected void paintForeground(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("serif", Font.BOLD, 20));
        g.drawString("Credits: "+fugitive.getCredits(), 380, 50);
        g.drawString("Lives: "+fugitive.getLives(), 380, 70);
        g.drawString("Timer: "+timerCounter, 380, 90);
    }

    public void actionPerformed(ActionEvent e) {
        timerCounter--;
        if(timerCounter <= 0) {
            System.exit(0);
        }
    }

}
