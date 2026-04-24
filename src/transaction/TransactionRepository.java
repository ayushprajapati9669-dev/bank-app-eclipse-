package transaction;

import java.util.*;

public class TransactionRepository {

    private Map<String, List<Transaction>> map = new HashMap<>();

    public void add(String acc, Transaction t) {
        map.computeIfAbsent(acc, k -> new ArrayList<>()).add(t);
    }

    public List<Transaction> get(String acc) {
        return map.getOrDefault(acc, new ArrayList<>());
    }
}