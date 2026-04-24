package account;

import java.util.*;

public class AccountRepository {

    private Map<String, Account> map = new HashMap<>();

    public void save(Account acc) {
        map.put(acc.getAccountNumber(), acc);
    }

    public Account find(String acc) {
        if (!map.containsKey(acc))
            throw new RuntimeException("Account not found!");
        return map.get(acc);
    }

    public List<Account> findAll() {
        return new ArrayList<>(map.values());
    }
}