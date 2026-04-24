package mainMethod;

import java.util.Scanner;
import bankservice.*;

public class MainMethod {

    public static void main(String[] args) {

        BankService bankService = new BankServiceImplementation();
        Scanner sc = new Scanner(System.in);

        System.out.println("WELCOME TO CONSOLE BANK\n");

        boolean running = true;

        while (running) {
            System.out.println("""
                    1) OPEN ACCOUNT
                    2) DEPOSIT
                    3) WITHDRAW
                    4) TRANSFER
                    5) ACCOUNT STATEMENT
                    6) LIST ACCOUNT
                    0) EXIT
                    """);

            System.out.print("ENTER CHOICE: ");
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "0" -> running = false;
                    case "1" -> openAccount(sc, bankService);
                    case "2" -> deposit(sc, bankService);
                    case "3" -> withdraw(sc, bankService);
                    case "4" -> transfer(sc, bankService);
                    case "5" -> accountStatement(sc, bankService);
                    case "6" -> listAccount(bankService);
                    default -> System.out.println("Invalid choice!\n");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage() + "\n");
            }
        }

        sc.close();
    }

    private static void openAccount(Scanner sc, BankService bankService) {
        System.out.print("CUSTOMER NAME: ");
        String name = sc.nextLine().trim();

        System.out.print("EMAIL ID: ");
        String email = sc.nextLine().trim();

        System.out.print("ACCOUNT TYPE (SAVINGS/CURRENT): ");
        String type = sc.nextLine().trim().toUpperCase();

        if (!type.equals("SAVINGS") && !type.equals("CURRENT")) {
            System.out.println("Invalid account type!\n");
            return;
        }

        System.out.print("INITIAL DEPOSIT (blank for 0): ");
        String input = sc.nextLine().trim();

        double amount = 0;
        if (!input.isBlank()) {
            try {
                amount = Double.parseDouble(input);
            } catch (Exception e) {
                System.out.println("Invalid amount!");
                return;
            }
        }

        String accNo = bankService.openAccount(name, email, type);
        System.out.println("ACCOUNT CREATED: " + accNo);

        if (amount > 0)
            bankService.deposit(accNo, amount, "Initial Deposit");

        System.out.println();
    }

    private static double readAmount(Scanner sc) {
        try {
            return Double.parseDouble(sc.nextLine().trim());
        } catch (Exception e) {
            throw new RuntimeException("Invalid amount!");
        }
    }

    private static void deposit(Scanner sc, BankService bankService) {
        System.out.print("ACCOUNT NUMBER: ");
        String acc = sc.nextLine().trim();

        System.out.print("AMOUNT: ");
        double amt = readAmount(sc);

        bankService.deposit(acc, amt, "Deposit");
        System.out.println("Deposited\n");
    }

    private static void withdraw(Scanner sc, BankService bankService) {
        System.out.print("ACCOUNT NUMBER: ");
        String acc = sc.nextLine().trim();

        System.out.print("AMOUNT: ");
        double amt = readAmount(sc);

        bankService.withdraw(acc, amt, "Withdraw");
        System.out.println("Withdrawn\n");
    }

    private static void transfer(Scanner sc, BankService bankService) {
        System.out.print("FROM ACCOUNT: ");
        String from = sc.nextLine().trim();

        System.out.print("TO ACCOUNT: ");
        String to = sc.nextLine().trim();

        System.out.print("AMOUNT: ");
        double amt = readAmount(sc);

        bankService.transfer(from, to, amt, "Transfer");
        System.out.println("Transfer Successful\n");
    }

    private static void accountStatement(Scanner sc, BankService bankService) {
        System.out.print("ACCOUNT NUMBER: ");
        String acc = sc.nextLine().trim();

        bankService.getAccountTransactions(acc).forEach(t -> {
            System.out.printf("%s | %s | %.2f | %s%n",
                    t.getType(), t.getAccountNumber(),
                    t.getAmount(), t.getTimesTamp());
        });

        System.out.println();
    }

    private static void listAccount(BankService bankService) {
        bankService.getAccountList().forEach(a ->
                System.out.println(a.getAccountNumber() + " | " +
                        a.getAccountType() + " | " + a.getBalance()));
        System.out.println();
    }
}