package ru.laker;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class BankAccount {

    private final UUID id;
    private final AtomicInteger balance;

    public BankAccount(int balance) {
        this.id = UUID.randomUUID();
        this.balance = new AtomicInteger(balance);
    }

    public void deposit(int amount) {
        balance.getAndAdd(amount);
    }

    public boolean withdraw(int amount) {
        return balance.getAndUpdate(current -> (current >= amount) ? current - amount : current) >= amount;
    }

    public UUID getId() {
        return id;
    }

    public int getBalance() {
        return balance.get();
    }
}
