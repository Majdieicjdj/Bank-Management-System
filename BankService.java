package com.bank;

public class BankService {
    private AccountDAO dao;

    // constructor injection – share the same DAO from BankingApp
    public BankService(AccountDAO dao) {
        this.dao = dao;
    }

    public void deposit(int id, double amount) {
        Account acc = dao.getAccount(id);
        if (acc != null) {
            acc.setBalance(acc.getBalance() + amount);
            dao.updateAccount(acc);
            System.out.println("✅ Deposited " + amount + ". New Balance: " + acc.getBalance());
        } else {
            System.out.println("⚠️ Account not found!");
        }
    }

    public void withdraw(int id, double amount) {
        Account acc = dao.getAccount(id);
        if (acc != null) {
            if (acc.getBalance() >= amount) {
                acc.setBalance(acc.getBalance() - amount);
                dao.updateAccount(acc);
                System.out.println("✅ Withdrawn " + amount + ". New Balance: " + acc.getBalance());
            } else {
                System.out.println("⚠️ Insufficient balance!");
            }
        } else {
            System.out.println("⚠️ Account not found!");
        }
    }
}
