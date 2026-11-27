package net;

import net.model.AccountStatus;
import net.model.AccountType;
import net.model.BankAccount;
import net.repository.AccountRepositoryImpl;
import net.util.JsonSerializer;

import java.util.List;

public class Application {
    public static void main(String[] args) throws InterruptedException {
        AccountRepositoryImpl repository = AccountRepositoryImpl.getInstance();
        if (repository != AccountRepositoryImpl.getInstance()) {
            throw new IllegalStateException("The repository should have only one instance");
        }
        System.out.println("Singleton : la même instance est partagée.");
        Thread[] workers = new Thread[10];
        for (int i = 0; i < workers.length; i++) {
            workers[i] = new Thread(repository::populateData);
            workers[i].start();
        }
        for (Thread worker : workers) {
            worker.join();
        }

        List<BankAccount> accounts = repository.findAll();
        long distinctIds = accounts.stream().map(BankAccount::getAccountId).distinct().count();
        if (accounts.size() != 100 || distinctIds != 100) {
            throw new IllegalStateException("Expected 100 accounts with distinct IDs");
        }
        System.out.println("Comptes créés par 10 threads : " + accounts.size());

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
