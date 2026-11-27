package net;

import net.model.AccountStatus;
import net.model.AccountType;
import net.model.BankAccount;
import net.repository.AccountRepositoryImpl;
import net.util.JsonSerializer;

public class Application {
    public static void main(String[] args) {
        AccountRepositoryImpl repository = new AccountRepositoryImpl();
        repository.populateData();
        JsonSerializer<BankAccount> serializer = new JsonSerializer<>();

        System.out.println("Compte 1 :");
        repository.findById(1L)
                .map(serializer::toJson)
                .ifPresentOrElse(System.out::println, () -> System.out.println("Compte introuvable"));

        System.out.println("Comptes courants actifs :");
        repository.search(account -> account.getType() == AccountType.CURRENT_ACCOUNT
                        && account.getStatus() == AccountStatus.ACTIVATED)
                .stream()
                .map(serializer::toJson)
                .forEach(System.out::println);
    }
}
