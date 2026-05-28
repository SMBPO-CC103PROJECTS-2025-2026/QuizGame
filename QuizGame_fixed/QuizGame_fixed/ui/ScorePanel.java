package ui;

import manager.ScoreManager;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;

public class ScorePanel extends JPanel {

    private JLabel scoreLabel;
    private JLabel greetingLabel;
    private ScoreManager scoreManager;

    public ScorePanel(ScoreManager scoreManager, Runnable onPlayAgain) {
        this.scoreManager = scoreManager;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(30, 30, 30));
        setBorder(new EmptyBorder(60, 40, 60, 40));

        JLabel title = new JLabel("Quiz Complete");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        greetingLabel = new JLabel();
        greetingLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        greetingLabel.setForeground(new Color(180, 180, 180));
        greetingLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        scoreLabel = new JLabel();
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setForeground(new Color(46, 200, 120));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton playAgainBtn = new JButton("Play Again");
        playAgainBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        playAgainBtn.setFont(new Font("Arial", Font.BOLD, 16));
        playAgainBtn.setBackground(new Color(46, 139, 87));
        playAgainBtn.setForeground(Color.WHITE);
        playAgainBtn.setFocusPainted(false);
        playAgainBtn.setMaximumSize(new Dimension(180, 46));
        playAgainBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        playAgainBtn.addActionListener(e -> onPlayAgain.run());

        add(Box.createVerticalGlue());
        add(title);
        add(Box.createVerticalStrut(16));
        add(greetingLabel);
        add(Box.createVerticalStrut(8));
        add(scoreLabel);
        add(Box.createVerticalStrut(30));
        add(playAgainBtn);
        add(Box.createVerticalGlue());
    }

    public void refresh(String name, int score, int total) {
        greetingLabel.setText(name + " scored " + score + " out of " + total + "!");
        scoreLabel.setText("Score " + score + " out of " + total);
        try {
            scoreManager.saveScore(name, score, total);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not save score: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Moved Player class outside the method (cannot define class inside method in Java)
    public static class Player {
        String name;
        int highScore;

        public Player(String name) {
            this.name = name;
            this.highScore = 0;
        }

        public void updateScore(int newScore) {
            if (newScore > highScore) {
                highScore = newScore;
            }
        }

        public void saveHighScore() {
            try (FileWriter writer = new FileWriter("highscore.txt", true)) {
                writer.write(name + " : " + highScore + "/10\n");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Error saving score");
            }
        }
    }
}