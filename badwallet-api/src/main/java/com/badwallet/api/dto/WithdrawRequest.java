package com.badwallet.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class WithdrawRequest {
    @NotBlank private String phoneNumber;
    @NotNull @DecimalMin("1.0") private BigDecimal amount;

    public WithdrawRequest() {
    }

    public WithdrawRequest(String phoneNumber, BigDecimal amount) {
        this.phoneNumber = phoneNumber;
        this.amount = amount;
    }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
