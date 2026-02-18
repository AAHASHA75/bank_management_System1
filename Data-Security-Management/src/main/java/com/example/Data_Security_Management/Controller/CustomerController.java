package com.example.Data_Security_Management.Controller;

import com.example.Data_Security_Management.Model.Customer;
import com.example.Data_Security_Management.Services.CustomerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CustomerController {

    @Autowired
    public CustomerServices customerServices;


    // Create Account
    @PostMapping("/createAccount")
    public String createAccount(@RequestBody Customer customer) {
        return customerServices.createAccount(customer);
    }

    // 🔹 View Balance
    @GetMapping("/balance/{accountNo}")
    public double viewBalance(@PathVariable Long accountNo) {
        return customerServices.viewBalance(accountNo);
    }

    // 🔹 Deposit
    @PostMapping("/deposit")
    public String deposit(@RequestParam Long accountNo,
                          @RequestParam double amount) {
        return customerServices.deposit(accountNo, amount);
    }

    // 🔹 Withdraw
    @PostMapping("/withdraw")
    public String withdraw(@RequestParam Long accountNo,
                           @RequestParam double amount) {
        return customerServices.withdraw(accountNo, amount);
    }

    // 🔹 Transfer
    @PostMapping("/transfer")
    public String transfer(@RequestParam Long fromAccNo,
                           @RequestParam Long toAccNo,
                           @RequestParam double amount) {
        return customerServices.transfer(fromAccNo, toAccNo, amount);
    }
}
