package com.bank.bankingapi.service;

import com.bank.bankingapi.model.Account;
import com.bank.bankingapi.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    private final AccountRepository repo;

    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    // Get balance
    public double getBalance(int id) {
        Account acc = repo.findById(id).orElseThrow();
        return acc.getBalance();
    }

    // 💰 DEPOSIT LOGIC
    public double deposit(int id, double amount) {

        if (amount <= 0) {
            throw new RuntimeException("Deposit amount must be positive");
        }

        Account acc = repo.findById(id).orElseThrow();

        acc.setBalance(acc.getBalance() + amount);

        repo.save(acc);

        return acc.getBalance();
    }
}
