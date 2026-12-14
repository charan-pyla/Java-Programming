import java.util.Scanner;

public class QuizApplication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int answer;

        do {
            System.out.println("What is the capital of India?");
            System.out.println("1. Mumbai");
            System.out.println("2. Hyderabad");
            System.out.println("3. New Delhi");
            System.out.println("4. Chennai");

            System.out.print("Enter your answer: ");
            answer = sc.nextInt();

            if (answer == 3) {
                System.out.println("Correct Answer!");
            } else {
                System.out.println("Wrong Answer! Try Again.");
            }

        } while (answer != 3);

        System.out.println("Quiz Completed!");

        sc.close();
    }
}
