package game;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * The HighScoreHandler class handles the reading and writing of scores of players of the game
 *
 * @author      Kanzah, Hussain, Kanzah.Hussain@city.ac.uk
 * @version     1.0
 * @since       1.0
 */
public class HighScoreHandler {
    private String fileName;

    /**
     * Constructor for HighScoreHandler
     *
     * @param fileName the fileName that is being written and read from
     */
    public HighScoreHandler(String fileName) {
        this.fileName = fileName;
    }

    /**
     * Updates the player's score by the given amount.
     *
     * @param name the name of the player
     * @param score the score of the player
     */
    public void writeHighScore(String name, int score) throws IOException {
        boolean append = true;
        FileWriter writer = null;
        try {
            writer = new FileWriter(fileName, append);
            writer.write(name + "," + score + "\n");
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
    }


//read from file

    /**
     * A list that stores the scores of all the players
     */
public ArrayList<String> readScores() throws IOException {
    ArrayList<String> scores = new ArrayList<>();
    FileReader fr = null;
    BufferedReader reader = null;
    try {
        System.out.println("Reading " + fileName + " ...");
        fr = new FileReader(fileName);
        reader = new BufferedReader(fr);
        String line = reader.readLine();
        while (line != null) {
            // file is assumed to contain one name, score pair per line
            scores.add(line);
            line = reader.readLine();
        }

        System.out.println("...done.");
    } finally {
        if (reader != null) {
            reader.close();
        }
        if (fr != null) {
            fr.close();
        }
        return scores;
    }
}
}

