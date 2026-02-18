package com.example.Data_Security_Management.Controller;

import com.example.Data_Security_Management.Model.Account;
import com.example.Data_Security_Management.Model.Customer;
import com.example.Data_Security_Management.Services.AdminService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AdminController {
    @Autowired
    private AdminService adminService;

    @GetMapping("/viewallcustomers")
    public List<Customer> viewallcustomers(){
        return adminService.viewallcustomers();
    }

    @GetMapping("/viewallaccounts")
    public List<Account> viewallaccounts(){
        return adminService.viewallaccounts();
    }

    @GetMapping("/block/{accountNo}")
    public String blockAccount(@PathVariable Long accountNo) {
        return adminService.blockAccount(accountNo);
    }

    @GetMapping("/unblock/{accountNo}")
    public String unblockAccount(@PathVariable Long accountNo) {
        return adminService.unblockAccount(accountNo);
    }


}
