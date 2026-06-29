package com.badwallet.api.service;

import com.badwallet.api.dto.*;
import com.badwallet.api.model.*;
import com.badwallet.api.patterns.factory.TransactionFactory;
import com.badwallet.api.patterns.observer.TransactionEvent;
import com.badwallet.api.patterns.observer.TransactionEventPublisher;
import com.badwallet.api.patterns.strategy.FeeStrategy;
import com.badwallet.api.repository.TransactionRepository;
import com.badwallet.api.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@Transactional
public class WalletService {

    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final FeeStrategy withdrawalFeeStrategy;
    private final TransactionFactory transactionFactory;
    private final TransactionEventPublisher eventPublisher;

    public WalletService(
        WalletRepository walletRepository,
        TransactionRepository transactionRepository,
        @Qualifier("withdrawalFeeStrategy") FeeStrategy withdrawalFeeStrategy,
        TransactionFactory transactionFactory,
        TransactionEventPublisher eventPublisher
    ) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
        this.withdrawalFeeStrategy = withdrawalFeeStrategy;
        this.transactionFactory = transactionFactory;
        this.eventPublisher = eventPublisher;
    }

    // ===== SEEDER =====
    public void seedDatabase(int numWallets, int eventsPerWallet) {
        String[] methods = {"CREDIT_CARD", "MOBILE_MONEY", "BANK_TRANSFER"};
        Random random = new Random();
        for (int i = 1; i <= numWallets; i++) {
            String phone = "+22177000000" + i;
            if (walletRepository.existsByPhoneNumber(phone)) continue;
            Wallet wallet = Wallet.builder()
                .phoneNumber(phone)
                .email("user" + i + "@badwallet.sn")
                .balance(BigDecimal.valueOf(50000 + random.nextInt(200000)))
                .code(String.format("WLT-%07d", i))
                .currency("XOF")
                .build();
            walletRepository.save(wallet);
            for (int j = 0; j < Math.min(eventsPerWallet, 5); j++) {
                Transaction tx = transactionFactory.createDepositTransaction(
                    wallet,
                    BigDecimal.valueOf(1000 + random.nextInt(50000)),
                    methods[random.nextInt(methods.length)]
                );
                wallet.setBalance(tx.getBalanceAfter());
                transactionRepository.save(tx);
            }
            walletRepository.save(wallet);
        }
    }

    // ===== CREATION =====
    public WalletResponse createWallet(CreateWalletRequest request) {
        if (walletRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new IllegalArgumentException("Un portefeuille existe déjà pour ce numéro : " + request.getPhoneNumber());
        }
        Wallet wallet = Wallet.builder()
            .phoneNumber(request.getPhoneNumber())
            .email(request.getEmail())
            .balance(request.getInitialBalance())
            .code(request.getCode())
            .currency(request.getCurrency())
            .build();
        walletRepository.save(wallet);
        return toResponse(wallet);
    }

    // ===== LISTING =====
    @Transactional(readOnly = true)
    public Page<WalletResponse> listWallets(Pageable pageable) {
        return walletRepository.findAll(pageable).map(this::toResponse);
    }

    // ===== CONSULTATION =====
    @Transactional(readOnly = true)
    public WalletResponse getWalletByPhone(String phone) {
        Wallet wallet = findByPhone(phone);
        return toResponse(wallet);
    }

    @Transactional(readOnly = true)
    public BigDecimal getBalance(String phone) {
        return findByPhone(phone).getBalance();
    }

    // ===== DEPOT =====
    public TransactionResponse deposit(Long walletId, DepositRequest request) {
        Wallet wallet = walletRepository.findById(walletId)
            .orElseThrow(() -> new IllegalArgumentException("Portefeuille introuvable : " + walletId));
        Transaction tx = transactionFactory.createDepositTransaction(wallet, request.getAmount(), request.getPaymentMethod());
        wallet.setBalance(tx.getBalanceAfter());
        walletRepository.save(wallet);
        transactionRepository.save(tx);
        eventPublisher.publish(new TransactionEvent(tx, wallet.getCode(), "DEPOSIT"));
        return toTransactionResponse(tx);
    }

    // ===== RETRAIT =====
    public TransactionResponse withdraw(WithdrawRequest request) {
        Wallet wallet = findByPhone(request.getPhoneNumber());
        BigDecimal fee = withdrawalFeeStrategy.calculateFee(request.getAmount());
        BigDecimal total = request.getAmount().add(fee);
        if (wallet.getBalance().compareTo(total) < 0) {
            throw new IllegalArgumentException("Solde insuffisant. Montant requis : " + total + " XOF");
        }
        Transaction tx = transactionFactory.createWithdrawalTransaction(wallet, request.getAmount(), fee);
        wallet.setBalance(tx.getBalanceAfter());
        walletRepository.save(wallet);
        transactionRepository.save(tx);
        eventPublisher.publish(new TransactionEvent(tx, wallet.getCode(), "WITHDRAWAL"));
        return toTransactionResponse(tx);
    }

    // ===== TRANSFERT =====
    public TransactionResponse transfer(TransferRequest request) {
        Wallet sender = findByPhone(request.getSenderPhone());
        Wallet receiver = findByPhone(request.getReceiverPhone());
        if (sender.getBalance().compareTo(request.getAmount()) < 0) {
            throw new IllegalArgumentException("Solde insuffisant pour le transfert.");
        }
        Transaction sentTx = transactionFactory.createTransferSentTransaction(sender, request.getAmount(), request.getReceiverPhone());
        sender.setBalance(sentTx.getBalanceAfter());
        Transaction receivedTx = transactionFactory.createTransferReceivedTransaction(receiver, request.getAmount(), request.getSenderPhone(), sentTx.getReference());
        receiver.setBalance(receivedTx.getBalanceAfter());
        walletRepository.save(sender);
        walletRepository.save(receiver);
        transactionRepository.save(sentTx);
        transactionRepository.save(receivedTx);
        eventPublisher.publish(new TransactionEvent(sentTx, sender.getCode(), "TRANSFER_SENT"));
        eventPublisher.publish(new TransactionEvent(receivedTx, receiver.getCode(), "TRANSFER_RECEIVED"));
        return toTransactionResponse(sentTx);
    }

    // ===== PAIEMENT =====
    public TransactionResponse pay(PayRequest request) {
        Wallet wallet = findByPhone(request.getPhoneNumber());
        if (wallet.getBalance().compareTo(request.getAmount()) < 0) {
            throw new IllegalArgumentException("Solde insuffisant pour le paiement.");
        }
        Transaction tx = transactionFactory.createPaymentTransaction(wallet, request.getAmount(), request.getServiceName());
        wallet.setBalance(tx.getBalanceAfter());
        walletRepository.save(wallet);
        transactionRepository.save(tx);
        eventPublisher.publish(new TransactionEvent(tx, wallet.getCode(), "PAYMENT"));
        return toTransactionResponse(tx);
    }

    // ===== PAIEMENT FACTURES SPECIFIQUES =====
    public List<TransactionResponse> payFactures(PayFacturesRequest request) {
        Wallet wallet = findByPhone(request.getPhoneNumber());
        return request.getFactureReferences().stream().map(ref -> {
            BigDecimal amount = BigDecimal.valueOf(5000);
            if (wallet.getBalance().compareTo(amount) < 0) {
                throw new IllegalArgumentException("Solde insuffisant pour payer la facture : " + ref);
            }
            Transaction tx = transactionFactory.createPaymentTransaction(wallet, amount, request.getServiceName() + " - " + ref);
            wallet.setBalance(tx.getBalanceAfter());
            walletRepository.save(wallet);
            transactionRepository.save(tx);
            eventPublisher.publish(new TransactionEvent(tx, wallet.getCode(), "PAYMENT"));
            return toTransactionResponse(tx);
        }).collect(Collectors.toList());
    }

    // ===== HISTORIQUE =====
    @Transactional(readOnly = true)
    public List<TransactionResponse> getTransactionHistory(String phone) {
        Wallet wallet = findByPhone(phone);
        return transactionRepository.findByWalletOrderByCreatedAtDesc(wallet)
            .stream().map(this::toTransactionResponse).collect(Collectors.toList());
    }

    // ===== HELPERS =====
    private Wallet findByPhone(String phone) {
        return walletRepository.findByPhoneNumber(phone)
            .orElseThrow(() -> new IllegalArgumentException("Portefeuille introuvable pour : " + phone));
    }

    private WalletResponse toResponse(Wallet w) {
        return WalletResponse.builder()
            .id(w.getId()).phoneNumber(w.getPhoneNumber()).email(w.getEmail())
            .balance(w.getBalance()).code(w.getCode()).currency(w.getCurrency())
            .active(w.isActive()).createdAt(w.getCreatedAt()).build();
    }

    private TransactionResponse toTransactionResponse(Transaction t) {
        return TransactionResponse.builder()
            .id(t.getId()).type(t.getType()).amount(t.getAmount())
            .balanceBefore(t.getBalanceBefore()).balanceAfter(t.getBalanceAfter())
            .description(t.getDescription()).reference(t.getReference())
            .createdAt(t.getCreatedAt()).status(t.getStatus()).build();
    }
}
