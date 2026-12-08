import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = 5000;
        int amount;

        while (balance > 0) {

            System.out.println("Available Balance: " + balance);
            System.out.print("Enter withdrawal amount (0 to exit): ");

            amount = sc.nextInt();

            if (amount == 0) {
                System.out.println("Thank you!");
                break;
            }

            if (amount > 0 && amount <= balance) {

                balance = balance - amount;

                System.out.println("Withdrawal Successful!");

            } else {
                System.out.println("Insufficient Balance or Invalid Amount!");
            }
        }

        System.out.println("Remaining Balance: " + balance);

        sc.close();
    }
}
