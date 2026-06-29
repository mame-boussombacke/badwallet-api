package com.badwallet.api.patterns.factory;

import com.badwallet.api.model.*;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.UUID;

/**
 * PATTERN FACTORY
 * Centralise la création des objets Transaction selon leur type.
 * Évite la duplication de code et garantit la cohérence des transactions créées.
 */
@Component
public class TransactionFactory {

    public Transaction createDepositTransaction(Wallet wallet, BigDecimal amount, String paymentMethod) {
        return Transaction.builder()
            .wallet(wallet)
            .type(TransactionType.DEPOSIT)
            .amount(amount)
            .balanceBefore(wallet.getBalance())
            .balanceAfter(wallet.getBalance().add(amount))
            .description("Dépôt via " + paymentMethod)
            .reference("DEP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
            .status(TransactionStatus.SUCCESS)
            .build();
    }

    public Transaction createWithdrawalTransaction(Wallet wallet, BigDecimal amount, BigDecimal fee) {
        BigDecimal totalDeducted = amount.add(fee);
        return Transaction.builder()
            .wallet(wallet)
            .type(TransactionType.WITHDRAWAL)
            .amount(amount)
            .balanceBefore(wallet.getBalance())
            .balanceAfter(wallet.getBalance().subtract(totalDeducted))
            .description(String.format("Retrait de %.0f XOF (frais: %.0f XOF)", amount, fee))
            .reference("WIT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
            .status(TransactionStatus.SUCCESS)
            .build();
    }

    public Transaction createTransferSentTransaction(Wallet sender, BigDecimal amount, String receiverPhone) {
        return Transaction.builder()
            .wallet(sender)
            .type(TransactionType.TRANSFER_SENT)
            .amount(amount)
            .balanceBefore(sender.getBalance())
            .balanceAfter(sender.getBalance().subtract(amount))
            .description("Transfert envoyé vers " + receiverPhone)
            .reference("TRF-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
            .status(TransactionStatus.SUCCESS)
            .build();
    }

    public Transaction createTransferReceivedTransaction(Wallet receiver, BigDecimal amount,
                                                          String senderPhone, String reference) {
        return Transaction.builder()
            .wallet(receiver)
            .type(TransactionType.TRANSFER_RECEIVED)
            .amount(amount)
            .balanceBefore(receiver.getBalance())
            .balanceAfter(receiver.getBalance().add(amount))
            .description("Transfert reçu de " + senderPhone)
            .reference(reference)
            .status(TransactionStatus.SUCCESS)
            .build();
    }

    public Transaction createPaymentTransaction(Wallet wallet, BigDecimal amount, String serviceName) {
        return Transaction.builder()
            .wallet(wallet)
            .type(TransactionType.PAYMENT)
            .amount(amount)
            .balanceBefore(wallet.getBalance())
            .balanceAfter(wallet.getBalance().subtract(amount))
            .description("Paiement facture " + serviceName)
            .reference("PAY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
            .status(TransactionStatus.SUCCESS)
            .build();
    }
}
