package game;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class HighScoreHandler {
    private String fileName;

    public HighScoreHandler(String fileName) {
        this.fileName = fileName;
    }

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
//            String[] tokens = line.split(",");
//            String name = tokens[0];
//            int score = Integer.parseInt(tokens[1]);
//            System.out.println("Name: " + name + ", Score: " + score);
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