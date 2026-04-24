package bankservice;

import java.time.LocalDateTime;
import java.util.*;

import account.*;
import transaction.*;
import enums.Type;

public class BankServiceImplementation implements BankService {

    AccountRepository repo = new AccountRepository();
    TransactionRepository tRepo = new TransactionRepository();

    public String openAccount(String name, String email, String type) {
        String accNo = "AC" + UUID.randomUUID().toString().substring(0, 6);
        repo.save(new Account(accNo, name, email, type));
        return accNo;
    }

    public List<Account> getAccountList() {
        return repo.findAll();
    }

    public void deposit(String acc, double amount, String note) {
        Account a = repo.find(acc);
        a.deposit(amount);

        tRepo.add(acc, new Transaction(UUID.randomUUID().toString(),
                acc, amount, note, Type.DEPOSIT, LocalDateTime.now()));
    }

    public void withdraw(String acc, double amount, String note) {
        Account a = repo.find(acc);

        if (a.getBalance() < amount)
            throw new RuntimeException("Insufficient balance");

        a.withdraw(amount);

        tRepo.add(acc, new Transaction(UUID.randomUUID().toString(),
                acc, amount, note, Type.WITHDRAW, LocalDateTime.now()));
    }

    public void transfer(String from, String to, double amt, String note) {
        if (from.equals(to))
            throw new RuntimeException("Same account!");

        withdraw(from, amt, "Transfer Out");
        deposit(to, amt, "Transfer In");
    }

    public List<Transaction> getAccountTransactions(String acc) {
        return tRepo.get(acc);
    }
}