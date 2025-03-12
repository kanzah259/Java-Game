package game;

import javax.swing.*;
import java.awt.*;

public class Level2 extends GameLevel{

    private Image background;

    public Level2(Game game) {
        super(game);
        background = new ImageIcon("data/background_night_city.jpg").getImage();
    }

    @Override
    public boolean isComplete() {
        return false;
    }

    @Override
    public Image getBackground() {
        return background;
    }
}
