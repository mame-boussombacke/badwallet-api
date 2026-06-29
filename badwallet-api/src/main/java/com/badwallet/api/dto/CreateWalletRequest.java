package com.badwallet.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class CreateWalletRequest {
    @NotBlank private String phoneNumber;
    private String email;
    @NotNull @DecimalMin("0.0") private BigDecimal initialBalance;
    @NotBlank private String code;
    @NotBlank private String currency;

    public CreateWalletRequest() {
    }

    public CreateWalletRequest(String phoneNumber, String email, BigDecimal initialBalance,
                               String code, String currency) {
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.initialBalance = initialBalance;
        this.code = code;
        this.currency = currency;
    }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public BigDecimal getInitialBalance() { return initialBalance; }
    public void setInitialBalance(BigDecimal initialBalance) { this.initialBalance = initialBalance; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}
