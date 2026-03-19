public class Main {
    public static void main(String[] args) {
        Quiz quiz = new Quiz();

        quiz.addQuestion(new Question(
            "Who directed Inception?",
            new String[]{"Christopher Nolan", "Steven Spielberg", "James Cameron", "Quentin Tarantino"},
            1
        ));

        quiz.addQuestion(new Question(
            "Which movie features the character Jack Sparrow?",
            new String[]{"Harry Potter", "Pirates of the Caribbean", "The Hobbit", "Titanic"},
            2
        ));

        quiz.addQuestion(new Question(
            "Which movie won Best Picture in 2020?",
            new String[]{"1917", "Joker", "Parasite", "Ford v Ferrari"},
            3
        ));

        quiz.start();
    }
}