package com.badwallet.api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "wallets")
public class Wallet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String phoneNumber;

    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private BigDecimal balance;

    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private String currency;

    @Column(nullable = false)
    private boolean active;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "wallet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Transaction> transactions = new ArrayList<>();

    public Wallet() {
    }

    public Wallet(Long id, String phoneNumber, String email, BigDecimal balance, String code,
                  String currency, boolean active, LocalDateTime createdAt, List<Transaction> transactions) {
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.balance = balance;
        this.code = code;
        this.currency = currency;
        this.active = active;
        this.createdAt = createdAt;
        this.transactions = transactions != null ? transactions : new ArrayList<>();
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public List<Transaction> getTransactions() { return transactions; }
    public void setTransactions(List<Transaction> transactions) { this.transactions = transactions; }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.active = true;
    }

    public static class Builder {
        private Long id;
        private String phoneNumber;
        private String email;
        private BigDecimal balance;
        private String code;
        private String currency;
        private boolean active;
        private LocalDateTime createdAt;
        private List<Transaction> transactions = new ArrayList<>();

        public Builder id(Long id) { this.id = id; return this; }
        public Builder phoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder balance(BigDecimal balance) { this.balance = balance; return this; }
        public Builder code(String code) { this.code = code; return this; }
        public Builder currency(String currency) { this.currency = currency; return this; }
        public Builder active(boolean active) { this.active = active; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder transactions(List<Transaction> transactions) { this.transactions = transactions; return this; }

        public Wallet build() {
            return new Wallet(id, phoneNumber, email, balance, code, currency, active, createdAt, transactions);
        }
    }
}
