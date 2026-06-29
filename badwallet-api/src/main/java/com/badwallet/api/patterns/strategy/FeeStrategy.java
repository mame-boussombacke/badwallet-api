package com.badwallet.api.patterns.strategy;

import java.math.BigDecimal;

/**
 * PATTERN STRATEGY
 * Interface définissant le contrat pour le calcul des frais.
 * Permet de changer dynamiquement l'algorithme de calcul des frais.
 */
public interface FeeStrategy {
    BigDecimal calculateFee(BigDecimal amount);
    String getStrategyName();
}
