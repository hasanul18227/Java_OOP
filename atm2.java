import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Get student ID (replace with actual logic to get student ID)
        String studentId = "123456789"; 

        Account account = new Account(studentId);
        ATM atm = new ATM(account);

        Scanner scanner = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\nATM Menu:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Change PIN");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;
                case 2:
                    atm.deposit();
                    break;
                case 3:
                    atm.withdraw();
                    break;
                case 4:
                    atm.changePin();
                    break;
                case 5:
                    System.out.println("Exiting ATM...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);
    }
}

class Account {
    private double balance;
    private String pin;

    // Constructor (initialize balance and pin based on student ID)
    public Account(String studentId) {
        // Extract last 4 digits for balance
        String balanceStr = studentId.substring(studentId.length() - 4);
        this.balance = Double.parseDouble(balanceStr);

        // Extract last 3 digits for pin
        String pinStr = studentId.substring(studentId.length() - 3);
        this.pin = pinStr;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
        }
    }

    public void changePin(String oldPin, String newPin) {
        if (oldPin.equals(this.pin)) {
            this.pin = newPin;
        }
    }
}

class ATM {
    private Account account;

    public ATM(Account account) {
        this.account = account;
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + account.getBalance());
    }

    public void deposit() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter amount to deposit: ");
        double amount = Double.parseDouble(scanner.nextLine());
        account.deposit(amount);
        System.out.println("Deposit successful!");
    }

    public void withdraw() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter amount to withdraw: ");
        double amount = Double.parseDouble(scanner.nextLine());
        account.withdraw(amount);
        System.out.println("Withdrawal successful!");
    }

    public void changePin() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter old PIN: ");
        String oldPin = scanner.nextLine();
        System.out.print("Enter new PIN: ");
        String newPin = scanner.nextLine();
        account.changePin(oldPin, newPin);
        System.out.println("PIN changed successfully!");
    }
}