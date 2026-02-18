package com.example.Data_Security_Management.Services;

import com.example.Data_Security_Management.Model.Account;
import com.example.Data_Security_Management.Model.Customer;
import com.example.Data_Security_Management.Repository.AccountRepository;
import com.example.Data_Security_Management.Repository.CustomerRepository;
import com.example.Data_Security_Management.Repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;

@Service
public class CustomerServices {

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private AccountRepository accountRepository;

    public String createAccount(Customer customer) {
        Customer newcustomer = customerRepository.save(customer);

        Account account = new Account();
        account.setBalance(0.0);
        account.setStatus(true);
        account.setCustomer(newcustomer);

        Account newaccount = accountRepository.save(account);

        return "Your account number is : "+newaccount.getAccountno();
    }

    @Autowired
    private TransactionRepository transactionRepository;

    // 🔹 View Balance
    public double viewBalance(Long accountNo) {

        Account account = accountRepository.findById(accountNo)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return account.getBalance();
    }

    // 🔹 Deposit
    @Transactional
    public String deposit(Long accountNo, double amount) {

        Account account = accountRepository.findById(accountNo)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (!account.isStatus())
            throw new RuntimeException("Account is blocked");

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);

        return "Deposit successful";
    }

    // 🔹 Withdraw
    @Transactional
    public String withdraw(Long accountNo, double amount) {

        Account account = accountRepository.findById(accountNo)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (!account.isStatus())
            throw new RuntimeException("Account is blocked");

        if (account.getBalance() < amount)
            throw new RuntimeException("Insufficient balance");

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);

        return "Withdrawal successful";
    }

    // 🔹 Transfer
    @Transactional
    public String transfer(Long fromAccNo, Long toAccNo, double amount) {

        Account fromAccount = accountRepository.findById(fromAccNo)
                .orElseThrow(() -> new RuntimeException("From account not found"));

        Account toAccount = accountRepository.findById(toAccNo)
                .orElseThrow(() -> new RuntimeException("To account not found"));

        if (!fromAccount.isStatus())
            throw new RuntimeException("Sender account blocked");

        if (fromAccount.getBalance() < amount)
            throw new RuntimeException("Insufficient balance");

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        return "Transfer successful";
    }

    public Customer findCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

}
