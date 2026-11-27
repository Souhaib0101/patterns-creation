package net.repository;

import net.model.BankAccount;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public interface AccountRepository {
    BankAccount save(BankAccount account);

    List<BankAccount> findAll();

    Optional<BankAccount> findById(Long accountId);

    List<BankAccount> search(Predicate<BankAccount> predicate);

    BankAccount update(BankAccount account);

    void deleteById(Long accountId);
}
