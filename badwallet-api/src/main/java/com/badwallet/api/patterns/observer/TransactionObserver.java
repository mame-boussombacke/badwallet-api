package com.badwallet.api.patterns.observer;

/**
 * PATTERN OBSERVER - Interface Observateur
 * Tout observateur de transactions doit implémenter cette interface.
 */
public interface TransactionObserver {
    void onTransactionCompleted(TransactionEvent event);
    String getObserverName();
}
