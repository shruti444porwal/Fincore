package com.fincore.account_service.controller;

import com.fincore.account_service.entity.Account;
import com.fincore.account_service.entity.Transaction;
import com.fincore.account_service.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.fincore.account_service.entity.Audit;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    // Create a new account
    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return accountService.createAccount(account);
    }

    // Get all accounts
    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    // Get account by ID
    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable UUID id) {
        return accountService.getAccountById(id);
    }

    // Deposit money
    @PutMapping("/{id}/deposit")
    public Account deposit(@PathVariable UUID id, @RequestBody BigDecimal amount) {
        return accountService.deposit(id, amount);
    }

    // Withdraw money
    @PutMapping("/{id}/withdraw")
    public Account withdraw(@PathVariable UUID id, @RequestBody BigDecimal amount) {
        return accountService.withdraw(id, amount);
    }

    // Get transaction statement for an account
    @GetMapping("/{id}/statement")
    public List<Transaction> getStatement(@PathVariable UUID id) {
        return accountService.getStatement(id);
    }

    // Freeze an account
    @PutMapping("/{id}/freeze")
    public Account freezeAccount(@PathVariable UUID id) {
        return accountService.freezeAccount(id);
    }

    // Close an account
    @PutMapping("/{id}/close")
    public Account closeAccount(@PathVariable UUID id) {
        return accountService.closeAccount(id);
    }

    // Reopen a frozen account
    @PutMapping("/{id}/reopen")
    public Account reopenAccount(@PathVariable UUID id) {
        return accountService.reopenAccount(id);
    }
    @GetMapping("/audit")
    public List<Audit> getAllAuditLogs() {
        return accountService.getAllAuditLogs();
    }
}