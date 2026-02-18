package com.example.Data_Security_Management.Services;

import com.example.Data_Security_Management.Model.Account;
import com.example.Data_Security_Management.Model.Customer;
import com.example.Data_Security_Management.Repository.AccountRepository;
import com.example.Data_Security_Management.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private AccountRepository accountRepository;

    public List<Customer> viewallcustomers() {
        return customerRepository.findAll();
    }

    public List<Account> viewallaccounts() {
        return accountRepository.findAll();
    }

    public String blockAccount(Long accountNo) {
        Account account = accountRepository.findById(accountNo)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        account.setStatus(false);
        accountRepository.save(account);
        return "Account blocked successfully";
    }

    public String unblockAccount(Long accountNo) {
        Account account = accountRepository.findById(accountNo)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        account.setStatus(true);
        accountRepository.save(account);
        return "Account unblocked successfully";
    }

}
