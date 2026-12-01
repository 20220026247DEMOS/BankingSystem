import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BankingSystem {

    private static final int MAX_LOGIN_ATTEMPTS = 3;

    public static void main(String[] args) {
        Map<String, Account> accounts = new HashMap<>();
        accounts.put("john", new Account("John", "1234", new BigDecimal("1000.00")));

        try (Scanner scanner = new Scanner(System.in)) {
            Account account = login(scanner, accounts);
            if (account == null) {
                System.out.println("Too many failed attempts. Goodbye.");
                return;
            }
            runMenu(scanner, account);
        }
    }

    private static Account login(Scanner scanner, Map<String, Account> accounts) {
        for (int attempt = 1; attempt <= MAX_LOGIN_ATTEMPTS; attempt++) {
            System.out.print("Account name: ");
            String name = scanner.nextLine().trim().toLowerCase();
            System.out.print("PIN: ");
            String pin = scanner.nextLine().trim();

            Account account = accounts.get(name);
            if (account != null && account.verifyPin(pin)) {
                return account;
            }
            System.out.println("Invalid account name or PIN.");
        }
        return null;
    }

    private static void runMenu(Scanner scanner, Account account) {
        int choice;
        do {
            printMenu();
            choice = readInt(scanner, "Enter choice: ");

            switch (choice) {
                case 1:
                    displayAccount(account);
                    break;
                case 2:
                    handleDeposit(scanner, account);
                    break;
                case 3:
                    handleWithdraw(scanner, account);
                    break;
                case 4:
                    System.out.println("Thank you for banking!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    private static void printMenu() {
        System.out.println("\n===== BANKING SYSTEM =====");
        System.out.println("1. Display Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
    }

    private static void displayAccount(Account account) {
        System.out.println("Account Name: " + account.getAccountName());
        System.out.println("Balance: " + account.getBalance().toPlainString());
    }

    private static void handleDeposit(Scanner scanner, Account account) {
        BigDecimal amount = readAmount(scanner);
        if (amount == null) {
            return;
        }
        try {
            account.deposit(amount);
            System.out.println("Deposit successful!");
            System.out.println("New Balance: " + account.getBalance().toPlainString());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleWithdraw(Scanner scanner, Account account) {
        BigDecimal amount = readAmount(scanner);
        if (amount == null) {
            return;
        }
        try {
            account.withdraw(amount);
            System.out.println("Withdrawal successful!");
            System.out.println("New Balance: " + account.getBalance().toPlainString());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static BigDecimal readAmount(Scanner scanner) {
        System.out.print("Enter amount: ");
        try {
            return new BigDecimal(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Please enter a number.");
            return null;
        }
    }
}