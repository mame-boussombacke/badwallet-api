package com.badwallet.api.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class WithdrawRequest {
    @NotBlank private String phoneNumber;
    @NotNull @DecimalMin("1.0") private java.math.BigDecimal amount;
}
