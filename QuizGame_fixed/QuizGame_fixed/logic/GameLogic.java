package logic;

import model.Question;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameLogic {

    private List<Question> questions;
    private int currentIndex;
    private int score;
    private boolean answered;
    private Random rand;
    private int randomQuestions;

    public GameLogic() throws IOException {
        questions = new ArrayList<>();
        currentIndex = 0;
        score = 0;
        answered = false;
        rand = new Random();
        loadQuestions();
        randomQuestions = rand.nextInt(questions.size());
    }

    private void loadQuestions() throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("questions.txt");
        if (is == null) throw new IOException("questions.txt not found");
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            int bar = line.indexOf("|");
            if (bar == -1) continue;
            String text = line.substring(0, bar).trim();
            String ans = line.substring(bar + 1).trim();
            boolean answer = ans.equalsIgnoreCase("true");
            questions.add(new Question(text, answer));
        }
        reader.close();
        if (questions.isEmpty()) throw new IOException("questions.txt has no valid questions.");
    }

    public boolean checkAnswer(boolean selected) {
        if (answered) throw new IllegalStateException("You already answered this question!");
        answered = true;
        boolean correct = selected == getCurrentQuestion().getAnswer();
        if (correct) score++;
        return correct;
    }

    public void nextQuestion() {
        currentIndex++;
        answered = false;
        randomQuestions = rand.nextInt(questions.size());
    }

    public Question getCurrentQuestion() { return questions.get(randomQuestions); }
    public boolean isAnswered() { return answered; }
    public int getScore() { return score; }
    public int getCurrentIndex() { return currentIndex; }
    public int getTotalQuestions() { return 10; }
    public boolean isFinished() { return currentIndex >= 10; }
}
