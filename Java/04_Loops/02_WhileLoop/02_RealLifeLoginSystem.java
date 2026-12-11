import java.util.Scanner;

public class RealLifeLoginSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String correctUsername = "admin";
        String correctPassword = "1234";

        int attempts = 3;
        boolean login = false;

        while (attempts > 0) {

            System.out.print("Enter username: ");
            String username = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (username.equals(correctUsername) &&
                password.equals(correctPassword)) {

                System.out.println("Login Successful!");
                login = true;
                break;

            } else {
                attempts--;
                System.out.println("Invalid credentials!");

                System.out.println("Attempts remaining: " + attempts);
            }
        }

        if (!login) {
            System.out.println("Account Locked!");
        }

        sc.close();
    }
}
