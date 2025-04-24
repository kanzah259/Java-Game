package game;

import city.cs.engine.SoundClip;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;

/**
 * The ControlPanel class handles the Graphical User Interface of the game
 * <p>
 * It handles the functionality of buttons: going to the next level, scores, and exit
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class ControlPanel {

    /**
     * Instance of mainPanel from JPanel class
     */
    private JPanel mainPanel;

    /**
     * Instance of nextLevelButton from JButton class
     */
    private JButton nextLevelButton;

    /**
     * Instance of exitButton from JButton class
     */
    private JButton exitButton;

    /**
     * Instance of highScoresButton from JButton class
     */
    private JButton highScoresButton;

    /**
     * Instance of game from Game class
     */
    private Game game;

    /**
     * Creates a next level button which switches to the next level when pressed
     *
     * @param game the game where the GUI is placed on
     */
    public ControlPanel(Game game) {
        this.game = game;
        nextLevelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("next level");
                game.goToNextLevel();
                game.getSoundManager().getTransitionSound().play();
            }
        });

        // exit button
        /**
         * Creates an exit game button which terminates the game when pressed
         *
         * @param game the game where the GUI is placed on
         */
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        /**
         * Creates a high score button which shows the scores of each player alongside their names
         *
         * @param game the game where the GUI is placed on
         */
        highScoresButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    ArrayList<String> scores = game.getScoreHandler().readScores();

                    JFrame frame = new JFrame("Top Scores");
                    JPanel panel = new JPanel();
                    JList list = new JList<>(scores.toArray());
                    panel.add(list);
                    frame.add(panel);
                    frame.setSize(300, 300);
                    frame.setLocationRelativeTo(null); //i added
                    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    frame.setVisible(true);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }

    /**
     * Getter for the Main Panel
     *
     * @return the mainPanel
     */
    public JPanel getMainPanel() {
        return mainPanel;
    }
}
