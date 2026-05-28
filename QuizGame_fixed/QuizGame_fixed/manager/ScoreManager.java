package manager;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.*;

public class ScoreManager {

    private static final String FILE_NAME = "scores.txt";

    public void saveScore(String name, int score, int total) throws IOException {
        int gameNumber = getGameCount() + 1;
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));
        writer.write("Game " + gameNumber + " Player name: " + name + ": Score " + score + " out of " + total);
        writer.newLine();
        writer.close();
    }

    private int getGameCount() throws IOException {
        File file = new File(FILE_NAME);
        if (file.exists()) return 0;
        int count = 0;
        BufferedReader reader = new BufferedReader(new FileReader(file));
        while (reader.readLine() != null) count++;
        reader.close();
        return count;
    }

    public List<String> loadScores() {
        List<String> scores = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (file.exists()) return scores;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) scores.add(line.trim());
            }
        } catch (IOException e) {
            // return whatever we have
        }
        return scores;
        
    }

    public int getHighestScore() throws IOException {
        File file = new File(FILE_NAME);
        if (file.exists()) return 0;
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;
        int highest = 0;
        while ((line = reader.readLine()) != null) {
            if (line.contains("Score ")) {
                String numPart = line.split("Score ")[1].split(" ")[0];
                int score = Integer.parseInt(numPart);
                if (score > highest) highest = score;
            }
        }
        reader.close();
        return highest;
    }

    public void showHighestScoreWindow() {
        SwingUtilities.invokeLater(() -> {
            int highestScore = 0;
            try {
                highestScore = getHighestScore();
            } catch (IOException e) {
                e.printStackTrace();
            }
            JFrame frame = new JFrame("Highest Score");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(300, 150);
            frame.setLocationRelativeTo(null);
            JLabel scoreLabel = new JLabel("Highest Score" + highestScore, SwingConstants.CENTER);
            scoreLabel.setFont(new Font("Arial", Font.BOLD, 18));
            scoreLabel.setForeground(Color.BLUE);
            frame.add(scoreLabel);
            frame.setVisible(true);
        });
    }

    public static void main(String[] args) {
        ScoreManager manager = new ScoreManager();
        try {
            manager.saveScore("Renz", 85, 100);
            manager.saveScore("Florence", 92, 100);
            manager.saveScore("Batman", 78, 100);
            manager.saveScore("Naruto", 95, 100);
        } catch (IOException e) {
            e.printStackTrace();
        }
        manager.showHighestScoreWindow();
    }
}
