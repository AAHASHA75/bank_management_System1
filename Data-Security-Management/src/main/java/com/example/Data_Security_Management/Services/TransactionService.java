package com.example.Data_Security_Management.Services;
import com.example.Data_Security_Management.Model.*;
import com.example.Data_Security_Management.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class TransactionService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public String transfer(Long fromAccNo, Long toAccNo, double amount) {

        Account fromAccount = accountRepository.findById(fromAccNo)
                .orElseThrow(() -> new RuntimeException("From Account not found"));

        Account toAccount = accountRepository.findById(toAccNo)
                .orElseThrow(() -> new RuntimeException("To Account not found"));

        // Check account status
        if (!fromAccount.isStatus())
            throw new RuntimeException("From Account is blocked");

        // Check balance
        if (fromAccount.getBalance() < amount)
            throw new RuntimeException("Insufficient balance");

        // Deduct & Add balance
        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        // Save Transaction
        Transaction transaction = new Transaction();
        transaction.setFromAccount(fromAccount);
        transaction.setToAccount(toAccount);
        transaction.setAmount(amount);
        transaction.setDate(LocalDateTime.now());
        transaction.setType("TRANSFER");

        transactionRepository.save(transaction);

        return "Transfer Successful";
    }
}
