import java.util.*;

public class Quiz {
    private List<Question> questions;
    private int score;

    public Quiz() {
        questions = new ArrayList<>();
        score = 0;
    }

    public void addQuestion(Question q) {
        questions.add(q);
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        Collections.shuffle(questions);

        for (Question q : questions) {
            q.displayQuestion();
            System.out.print("Your answer: ");
            int answer = scanner.nextInt();

            if (q.isCorrect(answer)) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong!");
                System.out.println("Correct answer: " + q.getCorrectAnswer());
            }
        }

        System.out.println("\nFinal Score: " + score + "/" + questions.size());
    }
}