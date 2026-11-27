package net.repository;

import net.model.AccountStatus;
import net.model.AccountType;
import net.model.BankAccount;
import net.model.BankDirector;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;

public final class AccountRepositoryImpl implements AccountRepository {
    private static final AccountRepositoryImpl INSTANCE = new AccountRepositoryImpl();

    private final Map<Long, BankAccount> accounts = new LinkedHashMap<>();
    private long accountCount;

    private AccountRepositoryImpl() {
    }

    public static AccountRepositoryImpl getInstance() {
        return INSTANCE;
    }

    @Override
    public synchronized BankAccount save(BankAccount account) {
        Objects.requireNonNull(account, "account");
        long accountId = ++accountCount;
        account.setAccountId(accountId);
        accounts.put(accountId, account);
        return account;
    }

    @Override
    public synchronized List<BankAccount> findAll() {
        return new ArrayList<>(accounts.values());
    }

    @Override
    public synchronized Optional<BankAccount> findById(Long accountId) {
        return Optional.ofNullable(accounts.get(accountId));
    }

    @Override
    public List<BankAccount> search(Predicate<BankAccount> predicate) {
        return findAll().stream().filter(predicate).toList();
    }

    @Override
    public synchronized BankAccount update(BankAccount account) {
        Long accountId = account.getAccountId();
        if (accounts.replace(accountId, account) == null) {
            throw new NoSuchElementException("Unknown account: " + accountId);
        }
        return account;
    }

    @Override
    public synchronized void deleteById(Long accountId) {
        accounts.remove(accountId);
    }

    public void populateData() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = 0; i < 10; i++) {
            BankAccount account = BankDirector.accountBuilder()
                    .balance(random.nextDouble(10_000, 20_000))
                    .currency(random.nextBoolean() ? "MAD" : "USD")
                    .type(random.nextBoolean() ? AccountType.CURRENT_ACCOUNT : AccountType.SAVING_ACCOUNT)
                    .status(random.nextBoolean() ? AccountStatus.CREATED : AccountStatus.ACTIVATED)
                    .build();
            save(account);
        }
    }
}
