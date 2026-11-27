package net.repository;

import net.model.BankAccount;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;

public class AccountRepositoryImpl implements AccountRepository {
    private final Map<Long, BankAccount> accounts = new LinkedHashMap<>();
    private long accountCount;

    @Override
    public BankAccount save(BankAccount account) {
        Objects.requireNonNull(account, "account");
        long accountId = ++accountCount;
        account.setAccountId(accountId);
        accounts.put(accountId, account);
        return account;
    }

    @Override
    public List<BankAccount> findAll() {
        return new ArrayList<>(accounts.values());
    }

    @Override
    public Optional<BankAccount> findById(Long accountId) {
        return Optional.ofNullable(accounts.get(accountId));
    }

    @Override
    public List<BankAccount> search(Predicate<BankAccount> predicate) {
        return findAll().stream().filter(predicate).toList();
    }

    @Override
    public BankAccount update(BankAccount account) {
        Long accountId = account.getAccountId();
        if (accounts.replace(accountId, account) == null) {
            throw new NoSuchElementException("Unknown account: " + accountId);
        }
        return account;
    }

    @Override
    public void deleteById(Long accountId) {
        accounts.remove(accountId);
    }
}
