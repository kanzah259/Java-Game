package game;

import city.cs.engine.UserView;
import city.cs.engine.World;

import javax.swing.*;
import java.awt.*;

public class GameView extends UserView {

    private Image background;

    private Fugitive fugitive;

    public GameView(GameWorld world, int width, int height, Fugitive fugitive) {
        super(world, width, height);
        background = new ImageIcon("data/rooftop-view-of-night-cityscape.jpg").getImage();
        this.fugitive = fugitive;
    }

    @Override //this will warn you if paintBackground method is actually in the superclass, if it's not then it will throw an error
    protected void paintBackground(Graphics2D g) {
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }

    protected void paintForeground(Graphics2D g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("serif", Font.BOLD, 20));
        g.drawString("Credits: "+fugitive.getCredits(), 450, 50);
        g.drawString("Lives: "+fugitive.getLives(), 450, 70);
    }

}
