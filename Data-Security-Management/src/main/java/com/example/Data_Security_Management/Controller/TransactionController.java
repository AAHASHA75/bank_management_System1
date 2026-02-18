package com.example.Data_Security_Management.Controller;
import com.example.Data_Security_Management.Services.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @PostMapping("/transfer")
    public String transfer(@RequestParam Long fromAccNo,
                           @RequestParam Long toAccNo,
                           @RequestParam double amount) {

        return transactionService.transfer(fromAccNo, toAccNo, amount);
    }
}
