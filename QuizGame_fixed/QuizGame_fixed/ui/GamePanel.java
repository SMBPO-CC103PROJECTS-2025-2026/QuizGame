package ui;

import logic.GameLogic;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;

public class GamePanel extends JPanel {

    private JLabel counterLabel;
    private JTextArea questionArea;
    private JButton trueBtn;
    private JButton falseBtn;
    private JButton nextButton;
    private GameLogic game;
    private Runnable onFinish;

    public GamePanel(){}

    public GamePanel(GameLogic game, Runnable onFinish) {
        this.game = game;
        this.onFinish = onFinish;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(30, 30, 30));
        setBorder(new EmptyBorder(40, 40, 40, 40));

        counterLabel = new JLabel();
        counterLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        counterLabel.setForeground(new Color(150, 150, 150));
        counterLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        questionArea = new JTextArea();
        questionArea.setFont(new Font("Arial", Font.PLAIN, 18));
        questionArea.setForeground(Color.WHITE);
        questionArea.setBackground(new Color(45, 45, 45));
        questionArea.setWrapStyleWord(true);
        questionArea.setLineWrap(true);
        questionArea.setFocusable(false);
        questionArea.setEditable(false);
        questionArea.setBorder(new EmptyBorder(20, 20, 20, 20));
        questionArea.setAlignmentX(Component.CENTER_ALIGNMENT);
        questionArea.setMaximumSize(new Dimension(480, 160));

        JPanel tfPanel = new JPanel(new GridLayout(1, 2, 16, 0));
        tfPanel.setBackground(new Color(30, 30, 30));
        tfPanel.setMaximumSize(new Dimension(480, 54));
        tfPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        trueBtn = new JButton("TRUE");
        trueBtn.setFont(new Font("Arial", Font.BOLD, 16));
        trueBtn.setBackground(new Color(60, 60, 60));
        trueBtn.setForeground(Color.WHITE);
        trueBtn.setFocusPainted(false);
        trueBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        trueBtn.addActionListener(e -> handleAnswer(true));

        falseBtn = new JButton("FALSE");
        falseBtn.setFont(new Font("Arial", Font.BOLD, 16));
        falseBtn.setBackground(new Color(60, 60, 60));
        falseBtn.setForeground(Color.WHITE);
        falseBtn.setFocusPainted(false);
        falseBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        falseBtn.addActionListener(e -> handleAnswer(false));

        tfPanel.add(trueBtn);
        tfPanel.add(falseBtn);

        nextButton = new JButton("Next \u2192");
        nextButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        nextButton.setFont(new Font("Arial", Font.BOLD, 16));
        nextButton.setBackground(new Color(70, 70, 70));
        nextButton.setForeground(new Color(150, 150, 150));
        nextButton.setFocusPainted(false);
        nextButton.setEnabled(false);
        nextButton.setMaximumSize(new Dimension(160, 44));
        nextButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        nextButton.addActionListener(e -> goNext());

        add(Box.createVerticalGlue());
        add(counterLabel);
        add(Box.createVerticalStrut(20));
        add(questionArea);
        add(Box.createVerticalStrut(20));
        add(tfPanel);
        add(Box.createVerticalStrut(16));
        add(nextButton);
        add(Box.createVerticalGlue());
    }

    public void loadQuestion() {
        counterLabel.setText("Question " + (game.getCurrentIndex() + 1) + " of " + game.getTotalQuestions());
        questionArea.setText(game.getCurrentQuestion().getText());
        trueBtn.setBackground(new Color(60, 60, 60));
        falseBtn.setBackground(new Color(60, 60, 60));
        trueBtn.setEnabled(true);
        falseBtn.setEnabled(true);
        nextButton.setEnabled(false);
        nextButton.setBackground(new Color(70, 70, 70));
        nextButton.setForeground(new Color(150, 150, 150));
    }

    private void handleAnswer(boolean selected) {
        if (game.isAnswered()) {
            JOptionPane.showMessageDialog(this, "You already answered this question", "Hold on", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            boolean correct = game.checkAnswer(selected);
            trueBtn.setEnabled(false);
            falseBtn.setEnabled(false);

            if (correct) {
                if (selected) {
                    trueBtn.setBackground(new Color(46, 139, 87));
                } else {
                    falseBtn.setBackground(new Color(46, 139, 87));
                }
            } else {
                if (selected) {
                    trueBtn.setBackground(new Color(180, 40, 40));
                } else {
                    falseBtn.setBackground(new Color(180, 40, 40));
                }
                if (game.getCurrentQuestion().getAnswer()) {
                    trueBtn.setBackground(new Color(46, 139, 87));
                } else {
                    falseBtn.setBackground(new Color(46, 139, 87));
                }
            }

            nextButton.setEnabled(true);
            nextButton.setBackground(new Color(46, 139, 87));
            nextButton.setForeground(Color.WHITE);

        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void goNext() {
        game.nextQuestion();
        if (game.isFinished()) {
            onFinish.run();
        } else {
            loadQuestion();
        }
    
    }
    {
    }
    }