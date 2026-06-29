package com.badwallet.api.patterns.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * PATTERN OBSERVER - Observateur concret
 * Loggue toutes les transactions complétées.
 */
@Component
public class TransactionLogger implements TransactionObserver {

    private static final Logger log = LoggerFactory.getLogger(TransactionLogger.class);

    @Override
    public void onTransactionCompleted(TransactionEvent event) {
        log.info("[TRANSACTION LOG] Type={} | Wallet={} | Amount={} | Status={}",
            event.getTransaction().getType(),
            event.getWalletCode(),
            event.getTransaction().getAmount(),
            event.getTransaction().getStatus());
    }

    @Override
    public String getObserverName() {
        return "TransactionLogger";
    }
}
