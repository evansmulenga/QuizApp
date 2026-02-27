import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        String[] questions = {
                "What is the capital of Zambia?",
                "What year was COVID?",
                "What color is the grass?",
                "Who is the best footballer in the world?",
                "The wheels on the bus go?",
        };

        String[] answers = {"lusaka", "2020", "green", "messi", "round and round"};

        System.out.println("Welcome to the Quiz!");
        System.out.println("------------------");

        for (int i = 0; i < questions.length; i++) {
            System.out.println("Q" + (i + 1) + ": " + questions[i]);
            System.out.print("Your answer: ");
            String userAnswer = scanner.nextLine().toLowerCase().trim();

            if (userAnswer.equals(answers[i])) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Answer was: " + answers[i] + "\n");
            }
        }

        System.out.println("------------------");
        System.out.println("Your final score: " + score + "/5");

        if (score == 5){
            System.out.println("Perfect!! Well done!!");
        } else if (score >= 3){
            System.out.println("Nice try!!");
        } else {
            System.out.println("Maybe next time!");
        }
        scanner.close();
    }
}