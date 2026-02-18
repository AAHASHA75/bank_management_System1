package com.example.Data_Security_Management.Repository;

import com.example.Data_Security_Management.Model.Account;
import com.example.Data_Security_Management.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

}
