package main;

import logic.GameLogic;
import manager.ScoreManager;
import ui.GamePanel;
import ui.MenuPanel;
import ui.ScorePanel;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class QuizGUI extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private ScoreManager scoreManager;
    private GameLogic game;
    private GamePanel gamePanel;
    private ScorePanel scorePanel;
    private MenuPanel menuPanel;

    private static final String CARD_MENU = "MENU";
    private static final String CARD_GAME = "GAME";
    private static final String CARD_SCORE = "SCORE";

    public QuizGUI() {
        scoreManager = new ScoreManager();
        gamePanel = new GamePanel();

        setTitle("True or False Quiz");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        menuPanel = new MenuPanel(this::startGame, scoreManager);
        scorePanel = new ScorePanel(scoreManager, this::startGame);

        mainPanel.add(menuPanel, CARD_MENU);
        mainPanel.add(scorePanel, CARD_SCORE);

        add(mainPanel);
        cardLayout.show(mainPanel, CARD_MENU);
        setVisible(true);
    }

    private void startGame() {
        try {
            game = new GameLogic();
            gamePanel = new GamePanel(game, this::showScore);
            mainPanel.add(gamePanel, CARD_GAME);
            mainPanel.revalidate();
            gamePanel.loadQuestion();
            cardLayout.show(mainPanel, CARD_GAME);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error loading questions" + ex.getMessage(), "Loading Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showScore() {
        if (game != null && scorePanel != null) {
            String name = menuPanel.getPlayerName();
            scorePanel.refresh(name, game.getScore(), game.getTotalQuestions());
            menuPanel.refreshLeaderboard();
            cardLayout.show(mainPanel, CARD_SCORE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(QuizGUI::new);
    }
}
