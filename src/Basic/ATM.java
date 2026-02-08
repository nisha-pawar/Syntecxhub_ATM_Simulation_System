package Basic;

import java.util.Scanner;

public class ATM {
    private Account account;
    private Scanner scanner = new Scanner(System.in);
    private boolean sessionActive = false;

    public ATM(Account account) {
        this.account = account;
    }

    public void start() {
        System.out.print("Enter your PIN: ");
        int pin = scanner.nextInt();

        if (account.verifyPin(pin)) {
            sessionActive = true;
            System.out.println("Login successful!");
            showMenu();
        } else {
            System.out.println("Incorrect PIN. Access denied.");
        }
    }

    private void showMenu() {
        while (sessionActive) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current Balance: ₹" + account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    account.deposit(scanner.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    account.withdraw(scanner.nextDouble());
                    break;

                case 4:
                    sessionActive = false;
                    System.out.println("Thank you for using the ATM. Logged out.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}


