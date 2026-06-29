package com.badwallet.api.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor
public class PayRequest {
    @NotBlank private String phoneNumber;
    @NotBlank private String serviceName;
    @NotNull @DecimalMin("1.0") private java.math.BigDecimal amount;
}
