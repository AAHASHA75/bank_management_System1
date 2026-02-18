package com.example.Data_Security_Management.Model;

import java.util.ArrayList;
import java.util.List;

public class Bank {

   private List<Customer> customers = new ArrayList<>();
   private List<Account> accounts = new ArrayList<>();

   // Create Account
   public void createAccount(Customer customer, Account account) {
      customers.add(customer);
      accounts.add(account);
   }

   // Find Customer
   public Customer findCustomer(Long customerId) {
      return customers.stream()
              .filter(c -> c.getCustomerId().equals(customerId))
              .findFirst()
              .orElse(null);
   }


   // Find Account
   public Account findAccount(Long accountNo) {
      return accounts.stream()
              .filter(a -> a.getAccountno().equals(accountNo))
              .findFirst()
              .orElse(null);
   }

}
