package com.badwallet.api.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class TransferRequest {
    @NotBlank private String senderPhone;
    @NotBlank private String receiverPhone;
    @NotNull @DecimalMin("1.0") private java.math.BigDecimal amount;
}
