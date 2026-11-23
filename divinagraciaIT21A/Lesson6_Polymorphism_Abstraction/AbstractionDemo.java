abstract class BankAccount {

    // Abstract method
    abstract void withdraw(double amount);

    // Regular method
    void displayMessage() {
        System.out.println("Welcome to the Bank Account System.");
    }
}

class SavingsAccount extends BankAccount {

    @Override
    void withdraw(double amount) {
        System.out.println("Withdrawn from Savings Account: " + amount);
    }
}

class CheckingAccount extends BankAccount {

    @Override
    void withdraw(double amount) {
        System.out.println("Withdrawn from Checking Account: " + amount);s
    }
}

public class AbstractionDemo {

public static void main(String[] args) {

    System.out.println("=== ABSTRACTION DEMO ===");

    BankAccount account1 = new SavingsAccount();
    BankAccount account2 = new CheckingAccount();

    account1.displayMessage();
    account1.withdraw(500);

    System.out.println();

    account2.displayMessage();
    account2.withdraw(1000);

    }
}
