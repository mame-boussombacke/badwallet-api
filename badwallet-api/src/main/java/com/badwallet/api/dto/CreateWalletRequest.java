package com.badwallet.api.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateWalletRequest {
    @NotBlank private String phoneNumber;
    private String email;
    @NotNull @DecimalMin("0.0") private java.math.BigDecimal initialBalance;
    @NotBlank private String code;
    @NotBlank private String currency;
}
