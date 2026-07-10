import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        short pin = 0;
        boolean authentic = false;
        byte numeberOfAttempts = 3;
        byte successfulTransactions = 0;
        double balance = 2500.75;
        Scanner scanner = new Scanner(System.in);
        while (numeberOfAttempts > 0) {
            System.out.println("Enter your pin: ");
            pin = scanner.nextShort();
            if (pin == 1234) {
                System.out.println("Welcome to your account!");
                authentic = true;
                break;
            } else {
                numeberOfAttempts--;
                System.out.println("Incorrect pin. You have " + numeberOfAttempts + " attempts left.");
            }
        }
        if (!authentic) {
            System.out.println("Your account is locked.");
        } else {
            byte choice = 0;
            do {
                showMenu();
                choice = scanner.nextByte();
                switch(choice) {
                    case 1 -> System.out.println("Your balance is: " + balance);
                    case 2 -> {
                        System.out.println("Enter amount to deposit: ");
                        double depositAmount = scanner.nextDouble();
                        if (depositAmount <= 0) {
                            System.out.println("Deposit amount must be greater than zero.");
                        } else {
                            balance += depositAmount;
                            successfulTransactions++;
                            System.out.println("Your new balance is: " + balance);
                        }
                    }
                    case 3 -> {
                        System.out.println("Enter amount to withdraw: ");
                        double withdrawAmount = scanner.nextDouble();
                        if (withdrawAmount > balance) {
                            System.out.println("Insufficient funds.");
                        } else if (withdrawAmount == 0){
                            System.out.println("Transaction cancelled.");
                        } else if (withdrawAmount < 0) {
                            System.out.println("Withdraw amount must be greater than zero.");
                        } else {
                            balance -= withdrawAmount;
                            successfulTransactions++;
                            if (balance == 0) {
                                System.out.println("Warning: Your account is now empty.");
                            }
                            System.out.println("Your new balance is: " + balance);
                        }
                    }
                    case 4 -> {
                        if (balance >= 5000) {
                            System.out.println("Your account status is: VIP Customer");
                        } else if (balance >= 1000) {
                            System.out.println("Your account status is: Regular Customer");
                        } else {
                            System.out.println("Your account status is: Low Balance");
                        }
                    }
                    case 5 -> {
                        System.out.println("Number of successful transactions: " + successfulTransactions);
                        System.out.println("Thank you for using our ATM. Goodbye!");
                    }
                    default -> System.out.println("Invalid option. Please try again.");
                }
            } while (choice != 5);
        }
    }

    public static void showMenu() {
        System.out.println("=========ATM=========");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Show Account Status");
        System.out.println("5. Exit");
        System.out.println("=======================");
    }
}