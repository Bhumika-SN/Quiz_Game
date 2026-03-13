public class Main {

    public static void main(String[] args) {

        Quiz quiz = new Quiz();

        quiz.addQuestion(new Question(
                "What is the capital of India?",
                "Mumbai", "Delhi", "Chennai", "Kolkata",
                2
        ));

        quiz.addQuestion(new Question(
                "Which language is used for Android development?",
                "Python", "Java", "C++", "Swift",
                2
        ));

        quiz.addQuestion(new Question(
                "Which company developed Java?",
                "Microsoft", "Google", "Sun Microsystems", "Apple",
                3
        ));

        quiz.startQuiz();
    }
}