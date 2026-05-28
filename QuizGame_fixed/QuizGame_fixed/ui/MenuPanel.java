package ui;

import manager.ScoreManager;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class MenuPanel extends JPanel {

    public String playerName = "";
    public JTextField nameInput;
    private JTextArea lbArea;
    private ScoreManager scoreManager;

    public MenuPanel(Runnable onNewGame, ScoreManager scoreManager) {
        this.scoreManager = scoreManager;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(30, 30, 30));
        setBorder(new EmptyBorder(40, 40, 20, 40));

        JLabel title = new JLabel("True or False Quiz");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("10 questions. How many can you get right?");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitle.setForeground(new Color(180, 180, 180));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel("Enter Your Name");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameInput = new JTextField();
        nameInput.setMaximumSize(new Dimension(250, 30));
        nameInput.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameInput.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton setNameBtn = new JButton("Set Player Name");
        setNameBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        setNameBtn.setFont(new Font("Arial", Font.BOLD, 16));
        setNameBtn.setBackground(new Color(70, 130, 180));
        setNameBtn.setForeground(Color.WHITE);
        setNameBtn.setFocusPainted(false);
        setNameBtn.setMaximumSize(new Dimension(200, 40));
        setNameBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setNameBtn.addActionListener(e -> setName());

        JButton newGameBtn = new JButton("New Game");
        newGameBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        newGameBtn.setFont(new Font("Arial", Font.BOLD, 18));
        newGameBtn.setBackground(new Color(46, 139, 87));
        newGameBtn.setForeground(Color.WHITE);
        newGameBtn.setFocusPainted(false);
        newGameBtn.setMaximumSize(new Dimension(200, 50));
        newGameBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        newGameBtn.addActionListener(e -> onNewGame.run());

        JLabel lbTitle = new JLabel("Leaderboard");
        lbTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lbTitle.setForeground(new Color(46, 200, 120));
        lbTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        lbArea = new JTextArea(5, 30);
        lbArea.setFont(new Font("Arial", Font.PLAIN, 13));
        lbArea.setBackground(new Color(45, 45, 45));
        lbArea.setForeground(Color.WHITE);
        lbArea.setEditable(false);
        lbArea.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));

        JScrollPane scrollPane = new JScrollPane(lbArea);
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setMaximumSize(new Dimension(500, 120));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));

        refreshLeaderboard();

        add(title);
        add(Box.createVerticalStrut(8));
        add(subtitle);
        add(Box.createVerticalStrut(24));
        add(nameLabel);
        add(Box.createVerticalStrut(8));
        add(nameInput);
        add(Box.createVerticalStrut(10));
        add(setNameBtn);
        add(Box.createVerticalStrut(20));
        add(newGameBtn);
        add(Box.createVerticalStrut(24));
        add(lbTitle);
        add(Box.createVerticalStrut(8));
        add(scrollPane);
        add(Box.createVerticalStrut(12));
    }

    public String getPlayerName() { return playerName; }

    public void setName() {
        String input = nameInput.getText().trim();
        if (input.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a name first!");
        } else {
            playerName = input;
            JOptionPane.showMessageDialog(this, "Welcome, " + playerName + "!");
        }
    }

    public void refreshLeaderboard() {
        List<String> scores = scoreManager.loadScores();
        if (scores.isEmpty()) {
            lbArea.setText("No scores yet.");
        } else {
            StringBuilder sb = new StringBuilder();
            for (String s : scores) sb.append(s).append("\n");
            lbArea.setText(sb.toString());
        }
    }
}
