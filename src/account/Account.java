package account;

public class Account {

    private String accountNumber;
    private String name;
    private String email;
    private String type;
    private double balance;

    public Account(String acc, String name, String email, String type) {
        this.accountNumber = acc;
        this.name = name;
        this.email = email;
        this.type = type;
    }

    public void deposit(double amt) {
        balance += amt;
    }

    public void withdraw(double amt) {
        balance -= amt;
    }

    public double getBalance() { return balance; }
    public String getAccountNumber() { return accountNumber; }
    public String getAccountType() { return type; }
}