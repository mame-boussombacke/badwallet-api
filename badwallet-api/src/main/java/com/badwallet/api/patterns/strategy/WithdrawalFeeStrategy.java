package com.badwallet.api.patterns.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * PATTERN STRATEGY - Stratégie concrète
 * Calcul des frais de retrait : 1% du montant, plafonné à 5000 XOF
 */
@Component("withdrawalFeeStrategy")
public class WithdrawalFeeStrategy implements FeeStrategy {

    private static final BigDecimal FEE_RATE = new BigDecimal("0.01");
    private static final BigDecimal MAX_FEE = new BigDecimal("5000");

    @Override
    public BigDecimal calculateFee(BigDecimal amount) {
        BigDecimal fee = amount.multiply(FEE_RATE).setScale(2, RoundingMode.HALF_UP);
        return fee.compareTo(MAX_FEE) > 0 ? MAX_FEE : fee;
    }

    @Override
    public String getStrategyName() {
        return "WITHDRAWAL_FEE_1_PERCENT_MAX_5000";
    }
}
