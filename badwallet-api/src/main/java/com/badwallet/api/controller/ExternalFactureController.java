package com.badwallet.api.controller;

import com.badwallet.api.dto.ApiResponse;
import com.badwallet.api.service.PaymentProxyService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * PROXY API - Délègue les appels vers payment-service (port 8081)
 */
@RestController
@RequestMapping("/api/external/factures")
public class ExternalFactureController {

    private final PaymentProxyService proxyService;

    public ExternalFactureController(PaymentProxyService proxyService) {
        this.proxyService = proxyService;
    }

    /** 2.2 - Factures impayées du mois en cours */
    @GetMapping("/{walletCode}/current")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getCurrentFactures(
        @PathVariable String walletCode,
        @RequestParam(required = false) String unite
    ) {
        List<Map<String, Object>> factures = proxyService.getCurrentFactures(walletCode, unite);
        return ResponseEntity.ok(ApiResponse.ok("Factures du mois en cours.", factures));
    }

    /** 2.4 - Factures impayées sur une période */
    @GetMapping("/{walletCode}/periode")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> getFacturesByPeriode(
        @PathVariable String walletCode,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin
    ) {
        List<Map<String, Object>> factures = proxyService.getFacturesByPeriode(walletCode, debut, fin);
        return ResponseEntity.ok(ApiResponse.ok("Factures sur la période.", factures));
    }
}
