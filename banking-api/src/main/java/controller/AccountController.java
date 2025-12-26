package com.bank.bankingapi.controller;

import com.bank.bankingapi.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/account")
@CrossOrigin(origins = "http://localhost:3000")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @GetMapping("/balance")
    public double getBalance() {
        return service.getBalance(1);
    }

    // 💰 DEPOSIT API
    @PostMapping("/deposit")
    public double deposit(@RequestParam double amount) {
        return service.deposit(1, amount);
    }
}
