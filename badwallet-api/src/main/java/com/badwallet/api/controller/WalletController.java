package com.badwallet.api.controller;

import com.badwallet.api.dto.*;
import com.badwallet.api.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    /** 1.1 - Seeder la base de données (Async) */
    @PostMapping("/seed")
    public ResponseEntity<ApiResponse<String>> seed(
        @RequestParam(defaultValue = "10") int numWallets,
        @RequestParam(defaultValue = "100") int eventsPerWallet
    ) {
        new Thread(() -> walletService.seedDatabase(numWallets, eventsPerWallet)).start();
        return ResponseEntity.accepted().body(
            ApiResponse.ok("Seeding lancé en arrière-plan pour " + numWallets + " portefeuilles.", null)
        );
    }

    /** 1.2 - Créer un nouveau portefeuille */
    @PostMapping
    public ResponseEntity<ApiResponse<WalletResponse>> createWallet(
        @Valid @RequestBody CreateWalletRequest request
    ) {
        WalletResponse wallet = walletService.createWallet(request);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.ok("Portefeuille créé avec succès.", wallet));
    }

    /** 1.3 - Lister tous les portefeuilles (Paginé) */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<WalletResponse>>> listWallets(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        Page<WalletResponse> wallets = walletService.listWallets(PageRequest.of(page, size));
        return ResponseEntity.ok(ApiResponse.ok("Liste des portefeuilles.", wallets));
    }

    /** 1.4 - Consulter un portefeuille par numéro de téléphone */
    @GetMapping("/{phone}")
    public ResponseEntity<ApiResponse<WalletResponse>> getWallet(
        @PathVariable String phone
    ) {
        WalletResponse wallet = walletService.getWalletByPhone(phone);
        return ResponseEntity.ok(ApiResponse.ok("Portefeuille trouvé.", wallet));
    }

    /** 1.5 - Consulter uniquement le solde */
    @GetMapping("/{phone}/balance")
    public ResponseEntity<ApiResponse<Map<String, BigDecimal>>> getBalance(
        @PathVariable String phone
    ) {
        BigDecimal balance = walletService.getBalance(phone);
        return ResponseEntity.ok(ApiResponse.ok("Solde du portefeuille.", Map.of("balance", balance)));
    }

    /** 1.6 - Effectuer un Dépôt */
    @PostMapping("/{id}/deposit")
    public ResponseEntity<ApiResponse<TransactionResponse>> deposit(
        @PathVariable Long id,
        @Valid @RequestBody DepositRequest request
    ) {
        TransactionResponse tx = walletService.deposit(id, request);
        return ResponseEntity.ok(ApiResponse.ok("Dépôt effectué avec succès.", tx));
    }

    /** 1.7 - Effectuer un Retrait (frais de 1% plafonnés à 5000 XOF) */
    @PostMapping("/withdraw")
    public ResponseEntity<ApiResponse<TransactionResponse>> withdraw(
        @Valid @RequestBody WithdrawRequest request
    ) {
        TransactionResponse tx = walletService.withdraw(request);
        return ResponseEntity.ok(ApiResponse.ok("Retrait effectué avec succès.", tx));
    }

    /** 1.8 - Effectuer un Transfert */
    @PostMapping("/transfer")
    public ResponseEntity<ApiResponse<TransactionResponse>> transfer(
        @Valid @RequestBody TransferRequest request
    ) {
        TransactionResponse tx = walletService.transfer(request);
        return ResponseEntity.ok(ApiResponse.ok("Transfert effectué avec succès.", tx));
    }

    /** 1.9 - Payer une facture via payment-service */
    @PostMapping("/pay")
    public ResponseEntity<ApiResponse<TransactionResponse>> pay(
        @Valid @RequestBody PayRequest request
    ) {
        TransactionResponse tx = walletService.pay(request);
        return ResponseEntity.ok(ApiResponse.ok("Paiement effectué avec succès.", tx));
    }

    /** 1.10 - Payer des factures spécifiques */
    @PostMapping("/pay-factures")
    public ResponseEntity<ApiResponse<List<TransactionResponse>>> payFactures(
        @Valid @RequestBody PayFacturesRequest request
    ) {
        List<TransactionResponse> txs = walletService.payFactures(request);
        return ResponseEntity.ok(ApiResponse.ok(txs.size() + " facture(s) payée(s) avec succès.", txs));
    }

    /** 1.11 - Historique des transactions */
    @GetMapping("/{phone}/transactions")
    public ResponseEntity<ApiResponse<List<TransactionResponse>>> getTransactions(
        @PathVariable String phone
    ) {
        List<TransactionResponse> txs = walletService.getTransactionHistory(phone);
        return ResponseEntity.ok(ApiResponse.ok("Historique des transactions.", txs));
    }
}
