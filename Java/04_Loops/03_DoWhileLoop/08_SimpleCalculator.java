import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);

        int result = 0;

        do {
            switch (op) {
                case '+':
                    result = a + b;
                    break;

                case '-':
                    result = a - b;
                    break;

                case '*':
                    result = a * b;
                    break;

                case '/':
                    if (b != 0) {
                        result = a / b;
                    } else {
                        System.out.println("Cannot divide by zero!");
                        sc.close();
                        return;
                    }
                    break;

                default:
                    System.out.println("Invalid operator!");
                    sc.close();
                    return;
            }

            System.out.println("Result = " + result);

        } while (false);

        sc.close();
    }
}
