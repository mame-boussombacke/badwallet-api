package com.badwallet.api.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class WalletResponse {
    private Long id;
    private String phoneNumber;
    private String email;
    private BigDecimal balance;
    private String code;
    private String currency;
    private boolean active;
    private LocalDateTime createdAt;
}
