package bankservice;

import java.util.List;
import account.Account;
import transaction.Transaction;

public interface BankService {

    String openAccount(String name, String email, String type);

    List<Account> getAccountList();

    void deposit(String acc, double amount, String note);

    void withdraw(String acc, double amount, String note);

    void transfer(String from, String to, double amount, String note);

    List<Transaction> getAccountTransactions(String acc);
}