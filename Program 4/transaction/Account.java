package transaction;

public class Account {
    private String accountNumber;
    private double balance;

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount. Must be positive.");
            return false;
        }
        balance += amount;
        System.out.printf("Deposited Rs. %.2f successfully.%n", amount);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount. Must be positive.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance for withdrawal of Rs. " + amount);
            return false;
        }
        balance -= amount;
        System.out.printf("Withdrew Rs. %.2f successfully.%n", amount);
        return true;
    }
}
