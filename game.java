import java.util.Scanner;

public class game {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int score = 0;

        // Question 1
        System.out.println("Question 1: What is the capital of France?");
        String answer1 = scanner.nextLine();

        if (answer1.equalsIgnoreCase("Paris")) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Oops, the correct answer is Paris.");
        }

        // Question 2
        System.out.println("Question 2: What is 5 + 7?");
        String answer2 = scanner.nextLine();

        if (answer2.equals("12")) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong answer.");
        }

        System.out.println("Your score is: " + score);

        scanner.close();
    }
}
