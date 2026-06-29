package com.badwallet.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class PayRequest {
    @NotBlank private String phoneNumber;
    @NotBlank private String serviceName;
    @NotNull @DecimalMin("1.0") private BigDecimal amount;

    public PayRequest() {
    }

    public PayRequest(String phoneNumber, String serviceName, BigDecimal amount) {
        this.phoneNumber = phoneNumber;
        this.serviceName = serviceName;
        this.amount = amount;
    }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
