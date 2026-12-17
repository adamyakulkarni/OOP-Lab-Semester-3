import transaction.Account;
import reports.TransactionReport;
import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter Initial Balance (Rs.): ");
        double initialBalance = sc.nextDouble();

        Account account = new Account(accNo, initialBalance);
        TransactionReport report = new TransactionReport();

        int choice;
        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Generate Transaction Report");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depAmt = sc.nextDouble();
                    boolean depOk = account.deposit(depAmt);
                    report.logTransaction("DEPOSIT", depAmt, depOk, account.getBalance());
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withAmt = sc.nextDouble();
                    boolean withOk = account.withdraw(withAmt);
                    report.logTransaction("WITHDRAW", withAmt, withOk, account.getBalance());
                    break;
                case 3:
                    report.generateReport(account);
                    break;
                case 4:
                    report.generateReport(account);
                    System.out.println("Exiting Bank Application.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
