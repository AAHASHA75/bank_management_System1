package com.example.Data_Security_Management.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.transaction.Status;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor(force = true)
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountno;

   @OneToOne
   @JoinColumn(name = "customer_id")
   private Customer customer;

    @Column(nullable = false)
    private double balance;


    @Column(nullable = false)
    private boolean status;
}
