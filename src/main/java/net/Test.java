package net;

import net.model.AccountStatus;
import net.model.AccountType;
import net.model.BankAccount;
import net.model.BankDirector;
import net.model.Customer;

public class Test {
    public static void main(String[] args) {
        BankAccount original = BankDirector.accountBuilder()
                .accountId(1L)
                .balance(8_000)
                .currency("MAD")
                .type(AccountType.SAVING_ACCOUNT)
                .status(AccountStatus.ACTIVATED)
                .customer(new Customer(1L, "Hassan"))
                .build();

        BankAccount alias = original;
        BankAccount clone = original.clone();
        if (clone == original || clone.getCustomer() == original.getCustomer()) {
            throw new IllegalStateException("Expected distinct account and customer instances");
        }

        original.setBalance(9_000);
        original.getCustomer().setName("Amine");
        if (clone.getBalance() != 8_000 || !"Hassan".equals(clone.getCustomer().getName())) {
            throw new IllegalStateException("Editing the original should not affect the clone");
        }

        System.out.println("Compte original : " + original);
        System.out.println("Alias (même référence) : " + alias);
        System.out.println("Prototype (copie indépendante) : " + clone);
    }
}
