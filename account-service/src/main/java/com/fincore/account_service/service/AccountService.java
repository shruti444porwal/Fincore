package com.fincore.account_service.service;

import com.fincore.account_service.entity.Account;
import com.fincore.account_service.entity.AccountStatus;
import com.fincore.account_service.entity.Audit;
import com.fincore.account_service.entity.Transaction;
import com.fincore.account_service.entity.TransactionType;

import com.fincore.account_service.repository.AccountRepository;
import com.fincore.account_service.repository.AuditRepository;
import com.fincore.account_service.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AuditRepository auditRepository;

    // Create a new account
    public Account createAccount(Account account) {
        Account saved = accountRepository.save(account);
        auditRepository.save(new Audit("Account created: " + saved.getAccId()));
        return saved;
    }

    // Get all accounts
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    // Get account by ID - REMOVED @Cacheable
    public Account getAccountById(UUID id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
    }

    // Deposit money into an account - REMOVED @CachePut
    public Account deposit(UUID id, BigDecimal amount) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
        if (account.getStatus() != AccountStatus.OPEN) {
            throw new RuntimeException("Account is not OPEN. Current status: " + account.getStatus());
        }
        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);

        Transaction txn = new Transaction(id, TransactionType.DEPOSIT, amount);
        transactionRepository.save(txn);

        auditRepository.save(new Audit("Deposit of " + amount + " to account " + id));

        return account;
    }

    // Withdraw money from an account - REMOVED @CachePut
    public Account withdraw(UUID id, BigDecimal amount) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
        if (account.getStatus() != AccountStatus.OPEN) {
            throw new RuntimeException("Account is not OPEN. Current status: " + account.getStatus());
        }
        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }
        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);

        Transaction txn = new Transaction(id, TransactionType.WITHDRAWAL, amount);
        transactionRepository.save(txn);

        auditRepository.save(new Audit("Withdrawal of " + amount + " from account " + id));

        return account;
    }

    // Get transaction history for an account
    public List<Transaction> getStatement(UUID accId) {
        return transactionRepository.findByAccId(accId);
    }

    // Freeze an account - REMOVED @CachePut
    public Account freezeAccount(UUID id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
        account.setStatus(AccountStatus.FROZEN);
        accountRepository.save(account);
        auditRepository.save(new Audit("Account frozen: " + id));
        return account;
    }

    // Close an account - REMOVED @CachePut
    public Account closeAccount(UUID id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
        account.setStatus(AccountStatus.CLOSED);
        accountRepository.save(account);
        auditRepository.save(new Audit("Account closed: " + id));
        return account;
    }

    // Reopen a frozen account - REMOVED @CachePut
    public Account reopenAccount(UUID id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new RuntimeException("Closed accounts cannot be reopened");
        }
        account.setStatus(AccountStatus.OPEN);
        accountRepository.save(account);
        auditRepository.save(new Audit("Account reopened: " + id));
        return account;
    }

    // Get all audit logs
    public List<Audit> getAllAuditLogs() {
        return auditRepository.findAll();
    }
}