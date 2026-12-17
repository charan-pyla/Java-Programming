// Creating a BankAccount class
class BankAccount {

    // Account details (Instance variables)
    String holderName;
    int accountNumber;
    String bankName;
    double balance;

    public static void main(String[] args) {

        // Creating first bank account object
        BankAccount a1 = new BankAccount();

        // Assigning first account details
        a1.holderName = "Rahul";
        a1.accountNumber = 12345;
        a1.bankName = "SBI";
        a1.balance = 50000;

        // Creating second bank account object
        BankAccount a2 = new BankAccount();

        // Assigning second account details
        a2.holderName = "Arjun";
        a2.accountNumber = 67890;
        a2.bankName = "HDFC";
        a2.balance = 75000;

        // Displaying first account details
        System.out.println("Account 1:");
        System.out.println("Name: " + a1.holderName);
        System.out.println("Account Number: " + a1.accountNumber);
        System.out.println("Bank: " + a1.bankName);
        System.out.println("Balance: " + a1.balance);

        // Displaying second account details
        System.out.println("\nAccount 2:");
        System.out.println("Name: " + a2.holderName);
        System.out.println("Account Number: " + a2.accountNumber);
        System.out.println("Bank: " + a2.bankName);
        System.out.println("Balance: " + a2.balance);
    }
}
