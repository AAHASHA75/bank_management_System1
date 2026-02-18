package com.example.Data_Security_Management.Controller;

import com.example.Data_Security_Management.Model.Account;
import com.example.Data_Security_Management.Services.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    // 🔹 View Account
    @GetMapping("/{accountNo}")
    public Account getAccount(@PathVariable Long accountNo) {
        return accountService.getAccount(accountNo);
    }

    // 🔹 Credit
    @PostMapping("/credit")
    public String credit(@RequestParam Long accountNo,
                         @RequestParam double amount) {
        return accountService.credit(accountNo, amount);
    }

    // 🔹 Debit
    @PostMapping("/debit")
    public String debit(@RequestParam Long accountNo,
                        @RequestParam double amount) {
        return accountService.debit(accountNo, amount);
    }

    // 🔹 Block
    @PutMapping("/block/{accountNo}")
    public String block(@PathVariable Long accountNo) {
        return accountService.blockAccount(accountNo);
    }

    // 🔹 Unblock
    @PutMapping("/unblock/{accountNo}")
    public String unblock(@PathVariable Long accountNo) {
        return accountService.unblockAccount(accountNo);
    }
}
