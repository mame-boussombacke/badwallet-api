package com.badwallet.payment.controller;

import com.badwallet.payment.model.Facture;
import com.badwallet.payment.service.FactureService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/factures")
public class FactureController {

    private final FactureService factureService;

    public FactureController(FactureService factureService) {
        this.factureService = factureService;
    }

    @PostMapping("/seed")
    public ResponseEntity<Map<String, String>> seed() {
        factureService.seedFactures();
        return ResponseEntity.ok(Map.of("message", "Factures seedées avec succès."));
    }

    @GetMapping("/{walletCode}/current")
    public ResponseEntity<List<Facture>> getCurrentFactures(
        @PathVariable String walletCode,
        @RequestParam(required = false) String unite
    ) {
        return ResponseEntity.ok(factureService.getCurrentFactures(walletCode, unite));
    }

    @GetMapping("/{walletCode}/periode")
    public ResponseEntity<List<Facture>> getFacturesByPeriode(
        @PathVariable String walletCode,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin
    ) {
        return ResponseEntity.ok(factureService.getFacturesByPeriode(walletCode, debut, fin));
    }

    @PutMapping("/{reference}/pay")
    public ResponseEntity<Facture> payFacture(@PathVariable String reference) {
        return ResponseEntity.ok(factureService.payFacture(reference));
    }
}
