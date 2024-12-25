import java.util.Scanner;

class ATMSystem {
    private int pin;          // PIN for authentication
    private int balance;      // Account balance

    // Constructor to initialize PIN and balance
    public ATMSystem(int pin, int balance) {
        this.pin = pin;
        this.balance = balance;
    }

    // Method to check balance
    public void checkBalance() {
        System.out.println("Your current balance is: " + balance);
    }

    // Method to deposit money
    public void depositMoney(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited " + amount);
        } else {
            System.out.println("Invalid amount.");
        }
    }

    // Method to withdraw money
    public void withdrawMoney(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrew " + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    // Method to change PIN
    public void changePIN(int oldPin, int newPin) {
        if (oldPin == pin) {
            pin = newPin;
            System.out.println("PIN changed successfully.");
        } else {
            System.out.println("Incorrect old PIN.");
        }
    }
}

public class atm1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize ATM with last 3 digits of student ID as PIN and last 4 digits as balance
        ATMSystem atm = new ATMSystem(789, 6789); // Example setup

        while (true) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Change PIN");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    int depositAmount = scanner.nextInt();
                    atm.depositMoney(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    int withdrawAmount = scanner.nextInt();
                    atm.withdrawMoney(withdrawAmount);
                    break;
                case 4:
                    System.out.print("Enter old PIN: ");
                    int oldPin = scanner.nextInt();
                    System.out.print("Enter new PIN: ");
                    int newPin = scanner.nextInt();
                    atm.changePIN(oldPin, newPin);
                    break;
                case 5:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
