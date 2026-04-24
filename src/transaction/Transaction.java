package transaction;

import java.time.LocalDateTime;
import enums.Type;

public class Transaction {

    private String id;
    private String accountNumber;
    private double amount;
    private String note;
    private Type type;
    private LocalDateTime time;

    public Transaction(String id, String acc, double amt, String note, Type type, LocalDateTime time) {
        this.id = id;
        this.accountNumber = acc;
        this.amount = amt;
        this.note = note;
        this.type = type;
        this.time = time;
    }

    public String getAccountNumber() { return accountNumber; }
    public double getAmount() { return amount; }
    public Type getType() { return type; }
    public LocalDateTime getTimesTamp() { return time; }
}