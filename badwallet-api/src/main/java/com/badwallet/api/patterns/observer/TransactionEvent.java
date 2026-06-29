package com.badwallet.api.patterns.observer;

import com.badwallet.api.model.Transaction;

/**
 * PATTERN OBSERVER - Événement
 * Encapsule les données d'un événement de transaction.
 */
public class TransactionEvent {
    private final Transaction transaction;
    private final String walletCode;
    private final String eventType;

    public TransactionEvent(Transaction transaction, String walletCode, String eventType) {
        this.transaction = transaction;
        this.walletCode = walletCode;
        this.eventType = eventType;
    }

    public Transaction getTransaction() { return transaction; }
    public String getWalletCode() { return walletCode; }
    public String getEventType() { return eventType; }
}
