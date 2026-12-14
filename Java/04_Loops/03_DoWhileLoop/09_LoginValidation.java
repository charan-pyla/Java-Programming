import java.util.Scanner;

public class LoginValidation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String password = "1234";
        String input;

        do {
            System.out.print("Enter password: ");
            input = sc.nextLine();

            if (input.equals(password)) {
                System.out.println("Login Successful!");
            } else {
                System.out.println("Wrong Password!");
            }

        } while (!input.equals(password));

        sc.close();
    }
}
