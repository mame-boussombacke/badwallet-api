package com.badwallet.api.dto;

import com.badwallet.api.model.TransactionStatus;
import com.badwallet.api.model.TransactionType;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class TransactionResponse {
    private Long id;
    private TransactionType type;
    private BigDecimal amount;
    private BigDecimal balanceBefore;
    private BigDecimal balanceAfter;
    private String description;
    private String reference;
    private LocalDateTime createdAt;
    private TransactionStatus status;
}
