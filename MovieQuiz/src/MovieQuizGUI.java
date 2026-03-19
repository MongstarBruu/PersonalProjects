import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.Timer;


import javax.swing.*;

public class MovieQuizGUI extends JFrame implements ActionListener {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private java.util.List<Question> questions;
    private int currentQuestion = 0;
    private int score = 0;
    private int delay = 1200;

    private JLabel questionLabel, scoreLabel, progressLabel;
    private JButton[] optionButtons;
    private JLabel feedbackLabel;
    private JProgressBar progressBar;

    public MovieQuizGUI() {
        setTitle("Quiz Game");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(180, 210, 205)); // soft teal
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        add(mainPanel);

        // Title
        JLabel title = new JLabel("QUIZ GAME");
        title.setFont(new Font("SansSerif", Font.BOLD, 36));
        title.setForeground(new Color(150, 0, 0));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(title);

        mainPanel.add(Box.createVerticalStrut(15));

        // Question
        questionLabel = new JLabel("Question");
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(questionLabel);

        mainPanel.add(Box.createVerticalStrut(20));

        // Options
        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new GridLayout(4, 1, 10, 10));
        optionsPanel.setOpaque(false);

        optionButtons = new JButton[4];
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = createStyledButton();
            optionButtons[i].addActionListener(this);
            optionsPanel.add(optionButtons[i]);
        }

        mainPanel.add(optionsPanel);

        mainPanel.add(Box.createVerticalStrut(15));

        // Feedback
        feedbackLabel = new JLabel(" ");
        feedbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        feedbackLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        mainPanel.add(feedbackLabel);

        mainPanel.add(Box.createVerticalStrut(10));

        // Bottom section
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        progressLabel = new JLabel("Question 1/3");
        bottomPanel.add(progressLabel, BorderLayout.WEST);

        scoreLabel = new JLabel("Score: 0");
        bottomPanel.add(scoreLabel, BorderLayout.EAST);

        mainPanel.add(bottomPanel);

        mainPanel.add(Box.createVerticalStrut(10));

        // Progress bar
        progressBar = new JProgressBar();
        progressBar.setValue(0);
        progressBar.setStringPainted(false);
        mainPanel.add(progressBar);

        loadQuestions();
        displayQuestion();

        setVisible(true);
    }

    private JButton createStyledButton() {
        JButton btn = new JButton();
        btn.setFocusPainted(false);
        btn.setBackground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return btn;
    }

    private void loadQuestions() {
        questions = new ArrayList<>();

        questions.add(new Question(
                "\"The first rule is: you don't talk about it\" refers to which movie?",
                new String[]{"The Island", "Unthinkable", "Fight Club", "American Pie"},
                3
        ));

        questions.add(new Question(
                "Who directed Inception?",
                new String[]{"Christopher Nolan", "Steven Spielberg", "James Cameron", "Quentin Tarantino"},
                1
        ));

        questions.add(new Question(
                "Which movie won Best Picture in 2020?",
                new String[]{"1917", "Joker", "Parasite", "Ford v Ferrari"},
                3
        ));

        questions.add(new Question(
                "Which movie features Jack Sparrow?",
                new String[]{"Harry Potter", "Pirates of the Caribbean", "The Hobbit", "Titanic"},
                2
        ));

        questions.add(new Question(
                "Who played Iron Man?",
                new String[]{"Chris Evans", "Robert Downey Jr.", "Chris Hemsworth", "Mark Ruffalo"},
                2
        ));

        questions.add(new Question(
                "Which movie is about dreams within dreams?",
                new String[]{"Interstellar", "Inception", "Tenet", "Shutter Island"},
                2
        ));

        questions.add(new Question(
                "Who directed Titanic?",
                new String[]{"James Cameron", "Nolan", "Spielberg", "Ridley Scott"},
                1
        ));

        questions.add(new Question(
                "Which movie features a talking donkey?",
                new String[]{"Madagascar", "Shrek", "Ice Age", "Toy Story"},
                2
        ));

        questions.add(new Question(
                "Which movie is set on Pandora?",
                new String[]{"Avatar", "Dune", "Star Wars", "Guardians of the Galaxy"},
                1
        ));

        questions.add(new Question(
                "Who is Batman in The Dark Knight?",
                new String[]{"Ben Affleck", "Christian Bale", "Robert Pattinson", "Michael Keaton"},
                2
        ));

        questions.add(new Question(
                "Which movie features dinosaurs cloned from DNA?",
                new String[]{"Jurassic Park", "King Kong", "Godzilla", "The Meg"},
                1
        ));

        questions.add(new Question(
                "Which movie is about a ship sinking after hitting an iceberg?",
                new String[]{"Poseidon", "Titanic", "The Perfect Storm", "Life of Pi"},
                2
        ));

        questions.add(new Question(
                "Who directed Pulp Fiction?",
                new String[]{"Tarantino", "Scorsese", "Kubrick", "Fincher"},
                1
        ));

        questions.add(new Question(
                "Which movie features the quote 'I am your father'?",
                new String[]{"Star Wars", "The Matrix", "Avengers", "Gladiator"},
                1
        ));

        questions.add(new Question(
                "Which movie is about a mathematician with schizophrenia?",
                new String[]{"The Imitation Game", "A Beautiful Mind", "Good Will Hunting", "Theory of Everything"},
                2
        ));

        questions.add(new Question(
                "Which movie features a clown villain named Joker?",
                new String[]{"The Batman", "The Dark Knight", "Suicide Squad", "Joker"},
                2
        ));

        questions.add(new Question(
                "Which movie is about time travel using a DeLorean?",
                new String[]{"Looper", "Back to the Future", "Tenet", "Interstellar"},
                2
        ));

        questions.add(new Question(
                "Who played Jack in Titanic?",
                new String[]{"Brad Pitt", "Leonardo DiCaprio", "Johnny Depp", "Tom Cruise"},
                2
        ));

        questions.add(new Question(
                "Which movie features a wizard named Gandalf?",
                new String[]{"Harry Potter", "Lord of the Rings", "Narnia", "Eragon"},
                2
        ));

        questions.add(new Question(
                "Which movie is about a theme park with cloned dinosaurs?",
                new String[]{"Jurassic World", "Jurassic Park", "Avatar", "King Kong"},
                2
        ));

        Collections.shuffle(questions);
    }

    private void displayQuestion() {
        if (currentQuestion < questions.size()) {
            Question q = questions.get(currentQuestion);

            questionLabel.setText(q.questionText);

            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText((char)('A' + i) + "  " + q.options[i]);
                optionButtons[i].setEnabled(true);
                optionButtons[i].setBackground(Color.WHITE);
            }

            progressLabel.setText("Question " + (currentQuestion + 1) + "/" + questions.size());
            progressBar.setValue((currentQuestion * 100) / questions.size());

            feedbackLabel.setText("");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Final Score: " + score + "/" + questions.size());
            System.exit(0);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Question q = questions.get(currentQuestion);

        for (int i = 0; i < 4; i++) {
            if (e.getSource() == optionButtons[i]) {

                for (JButton btn : optionButtons) {
                    btn.setEnabled(false);
                }

                if (i + 1 == q.correctAnswer) {
                    optionButtons[i].setBackground(new Color(144, 238, 144));
                    feedbackLabel.setText("✅ Correct!");
                    score++;
                } else {
                    optionButtons[i].setBackground(new Color(255, 182, 193));
                    feedbackLabel.setText("❌ Wrong! Correct: " + q.getCorrectAnswer());

                    // highlight correct
                    optionButtons[q.correctAnswer - 1].setBackground(new Color(144, 238, 144));
                }

                scoreLabel.setText("Score: " + score);

                // Auto next after delay
                javax.swing.Timer timer = new javax.swing.Timer(1200, evt -> {
                    currentQuestion++;
                    displayQuestion();
                });
                timer.setRepeats(false); // IMPORTANT
                timer.start();

                break;
            }
        }  
    }
    public static void main(String[] args) {
        new MovieQuizGUI();
    }
}
        