package com.badwallet.api.patterns.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

/**
 * PATTERN OBSERVER - Observateur concret
 * Alerte quand le solde devient inférieur à un seuil.
 */
@Component
public class BalanceAlertObserver implements TransactionObserver {

    private static final Logger log = LoggerFactory.getLogger(BalanceAlertObserver.class);
    private static final BigDecimal LOW_BALANCE_THRESHOLD = new BigDecimal("5000");

    @Override
    public void onTransactionCompleted(TransactionEvent event) {
        BigDecimal balanceAfter = event.getTransaction().getBalanceAfter();
        if (balanceAfter.compareTo(LOW_BALANCE_THRESHOLD) < 0) {
            log.warn("[ALERT] Solde bas pour le portefeuille {} : {} XOF",
                event.getWalletCode(), balanceAfter);
        }
    }

    @Override
    public String getObserverName() {
        return "BalanceAlertObserver";
    }
}
