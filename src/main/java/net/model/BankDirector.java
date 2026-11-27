package net.model;

public final class BankDirector {
    private BankDirector() {
    }

    public static BankAccount.AccountBuilder accountBuilder() {
        return BankAccount.builder();
    }
}
