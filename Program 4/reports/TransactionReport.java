package reports;

import transaction.Account;
import java.util.ArrayList;
import java.util.List;

public class TransactionReport {
    private final List<String> entries = new ArrayList<>();

    public void logTransaction(String action, double amount, boolean success, double balanceAfter) {
        String status = success ? "SUCCESS" : "FAILED";
        entries.add(String.format("%-10s | Rs. %8.2f | %-7s | Balance: Rs. %8.2f",
                action, amount, status, balanceAfter));
    }

    public void generateReport(Account account) {
        System.out.println("\nTransaction Report:");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("--------------------------------------------------------");
        for (String entry : entries) {
            System.out.println(entry);
        }
        System.out.println("--------------------------------------------------------");
        System.out.printf("Closing Balance: Rs. %.2f%n", account.getBalance());
    }
}
