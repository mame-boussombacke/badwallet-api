package com.badwallet.api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class WalletResponse {
    private Long id;
    private String phoneNumber;
    private String email;
    private BigDecimal balance;
    private String code;
    private String currency;
    private boolean active;
    private LocalDateTime createdAt;

    public WalletResponse() {
    }

    public WalletResponse(Long id, String phoneNumber, String email, BigDecimal balance,
                          String code, String currency, boolean active, LocalDateTime createdAt) {
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.balance = balance;
        this.code = code;
        this.currency = currency;
        this.active = active;
        this.createdAt = createdAt;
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

    public static class Builder {
        private Long id;
        private String phoneNumber;
        private String email;
        private BigDecimal balance;
        private String code;
        private String currency;
        private boolean active;
        private LocalDateTime createdAt;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder phoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder balance(BigDecimal balance) { this.balance = balance; return this; }
        public Builder code(String code) { this.code = code; return this; }
        public Builder currency(String currency) { this.currency = currency; return this; }
        public Builder active(boolean active) { this.active = active; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public WalletResponse build() {
            return new WalletResponse(id, phoneNumber, email, balance, code, currency, active, createdAt);
        }
    }
}
