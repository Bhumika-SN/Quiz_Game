import java.util.ArrayList;
import java.util.Scanner;

class Quiz {

    ArrayList<Question> questions = new ArrayList<>();
    int score = 0;

    void addQuestion(Question q) {
        questions.add(q);
    }

    void startQuiz() {

        Scanner sc = new Scanner(System.in);

        for (Question q : questions) {

            q.displayQuestion();

            System.out.print("Enter your answer: ");
            int userAnswer = sc.nextInt();

            if (userAnswer == q.correctAnswer) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong!\n");
            }
        }

        System.out.println("Your Score: " + score + "/" + questions.size());
    }
}