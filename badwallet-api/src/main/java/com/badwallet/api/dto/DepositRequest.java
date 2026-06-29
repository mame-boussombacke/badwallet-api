package com.badwallet.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class DepositRequest {
    @NotNull @DecimalMin("1.0") private BigDecimal amount;
    @NotBlank private String paymentMethod;

    public DepositRequest() {
    }

    public DepositRequest(BigDecimal amount, String paymentMethod) {
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
}
