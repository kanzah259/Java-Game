package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;

public class ControlPanel {
    private JPanel mainPanel;
    private JButton nextLevelButton;
    private JButton exitButton;
    private JButton highScoresButton;

    private Game game;

    public ControlPanel(Game game) {
        this.game = game;
        nextLevelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("next level");
                game.goToNextLevel();
            }
        });



        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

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

    public JPanel getMainPanel() {
        return mainPanel;
    }
}
