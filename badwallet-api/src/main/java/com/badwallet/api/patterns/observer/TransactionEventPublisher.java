package com.badwallet.api.patterns.observer;

import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

/**
 * PATTERN OBSERVER - Sujet (Subject/Publisher)
 * Gère les abonnements et notifie tous les observateurs lors d'une transaction.
 */
@Component
public class TransactionEventPublisher {

    private final List<TransactionObserver> observers = new ArrayList<>();

    public TransactionEventPublisher(List<TransactionObserver> observers) {
        this.observers.addAll(observers);
    }

    public void subscribe(TransactionObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(TransactionObserver observer) {
        observers.remove(observer);
    }

    public void publish(TransactionEvent event) {
        observers.forEach(obs -> obs.onTransactionCompleted(event));
    }
}
