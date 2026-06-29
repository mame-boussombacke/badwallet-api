package com.badwallet.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class TransferRequest {
    @NotBlank private String senderPhone;
    @NotBlank private String receiverPhone;
    @NotNull @DecimalMin("1.0") private BigDecimal amount;

    public TransferRequest() {
    }

    public TransferRequest(String senderPhone, String receiverPhone, BigDecimal amount) {
        this.senderPhone = senderPhone;
        this.receiverPhone = receiverPhone;
        this.amount = amount;
    }

    public String getSenderPhone() { return senderPhone; }
    public void setSenderPhone(String senderPhone) { this.senderPhone = senderPhone; }

    public String getReceiverPhone() { return receiverPhone; }
    public void setReceiverPhone(String receiverPhone) { this.receiverPhone = receiverPhone; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
