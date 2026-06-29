package com.badwallet.api.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class DepositRequest {
    @NotNull @DecimalMin("1.0") private java.math.BigDecimal amount;
    @NotBlank private String paymentMethod;
}
