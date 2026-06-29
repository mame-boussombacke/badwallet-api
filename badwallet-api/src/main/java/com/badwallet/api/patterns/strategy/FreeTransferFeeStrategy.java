package com.badwallet.api.patterns.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

/**
 * PATTERN STRATEGY - Stratégie concrète
 * Transferts sans frais
 */
@Component("freeTransferFeeStrategy")
public class FreeTransferFeeStrategy implements FeeStrategy {

    @Override
    public BigDecimal calculateFee(BigDecimal amount) {
        return BigDecimal.ZERO;
    }

    @Override
    public String getStrategyName() {
        return "FREE_TRANSFER";
    }
}
