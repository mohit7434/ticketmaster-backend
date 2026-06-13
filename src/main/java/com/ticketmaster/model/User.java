package com.ticketmaster.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "users") // Avoids collision with SQL's restricted keyword 'USER'
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    // We use BigDecimal for financial money data to completely eliminate double floating-point rounding bugs
    @Column(nullable = false)
    private BigDecimal balance;

    // --- Constructors ---
    public User() {}

    public User(String name, String email, BigDecimal balance) {
        this.name = name;
        this.email = email;
        this.balance = balance;
    }

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}