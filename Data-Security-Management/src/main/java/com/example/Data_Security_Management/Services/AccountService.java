package com.example.Data_Security_Management.Services;

import com.example.Data_Security_Management.Model.Account;
import com.example.Data_Security_Management.Repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepository;

    // 🔹 View Account
    public Account getAccount(Long accountNo) {
        return accountRepository.findById(accountNo)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    // 🔹 Credit (Add Money)
    @Transactional
    public String credit(Long accountNo, double amount) {

        Account account = getAccount(accountNo);

        if (!account.isStatus())
            throw new RuntimeException("Account is BLOCKED");

        if (amount <= 0)
            throw new RuntimeException("Invalid amount");

        account.setBalance(account.getBalance() + amount);

        accountRepository.save(account);

        return "Amount credited successfully";
    }

    // 🔹 Debit (Withdraw Money)
    @Transactional
    public String debit(Long accountNo, double amount) {

        Account account = getAccount(accountNo);

        if (!account.isStatus())
            throw new RuntimeException("Account is BLOCKED");

        if (amount <= 0)
            throw new RuntimeException("Invalid amount");

        if (account.getBalance() < amount)
            throw new RuntimeException("Insufficient balance");

        account.setBalance(account.getBalance() - amount);

        accountRepository.save(account);

        return "Amount debited successfully";
    }

    // 🔹 Block Account
    public String blockAccount(Long accountNo) {

        Account account = getAccount(accountNo);
        account.setStatus(false);
        accountRepository.save(account);

        return "Account blocked successfully";
    }

    // 🔹 Unblock Account
    public String unblockAccount(Long accountNo) {

        Account account = getAccount(accountNo);
        account.setStatus(true);
        accountRepository.save(account);

        return "Account unblocked successfully";
    }

    public Account findAccount(Long accountNo) {
        return accountRepository.findById(accountNo)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }
}
