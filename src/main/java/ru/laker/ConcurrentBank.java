package ru.laker;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentBank {

    private final Map<UUID, BankAccount> accounts = new ConcurrentHashMap<>();

    public BankAccount createAccount(int balance) {
        BankAccount account =  new BankAccount(balance);
        accounts.put(account.getId(), account);
        return account;
    }

    public void transfer(BankAccount from, BankAccount to, int amount) {
        synchronized (from.getId().compareTo(to.getId()) < 0 ? from : to) {
            synchronized (from.getId().compareTo(to.getId()) < 0 ? to : from) {
                if (from.withdraw(amount)) {
                    to.deposit(amount);
                }
            }
        }
    }

    public int getTotalBalance() {
        return accounts.values().stream()
                .mapToInt(BankAccount::getBalance)
                .sum();
    }
}
