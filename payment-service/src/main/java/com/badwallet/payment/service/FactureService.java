package com.badwallet.payment.service;

import com.badwallet.payment.model.Facture;
import com.badwallet.payment.model.FactureStatut;
import com.badwallet.payment.repository.FactureRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
@Transactional
public class FactureService {

    private final FactureRepository factureRepository;

    public FactureService(FactureRepository factureRepository) {
        this.factureRepository = factureRepository;
    }

    public void seedFactures() {
        String[] wallets = {"WLT-0000001","WLT-0000002","WLT-0000003","WLT-0000004","WLT-0000005"};
        String[] services = {"ISM", "WOYAFAL", "SDE", "SENELEC"};
        Random rnd = new Random();
        for (String wallet : wallets) {
            for (String svc : services) {
                for (int i = 1; i <= 3; i++) {
                    String ref = "FAC-" + svc + "-" + wallet.replaceAll("[^0-9]", "") + "-" + i;
                    if (factureRepository.findByReference(ref).isEmpty()) {
                        factureRepository.save(Facture.builder()
                            .reference(ref)
                            .walletCode(wallet)
                            .serviceName(svc)
                            .montant(BigDecimal.valueOf(3000 + rnd.nextInt(20000)))
                            .statut(FactureStatut.IMPAYE)
                            .dateFacture(LocalDate.now().minusDays(rnd.nextInt(30)))
                            .build());
                    }
                }
            }
        }
    }

    @Transactional(readOnly = true)
    public List<Facture> getCurrentFactures(String walletCode, String unite) {
        if (unite != null && !unite.isBlank()) {
            return factureRepository.findByWalletCodeAndServiceNameAndStatut(walletCode, unite, FactureStatut.IMPAYE);
        }
        return factureRepository.findByWalletCodeAndStatut(walletCode, FactureStatut.IMPAYE);
    }

    @Transactional(readOnly = true)
    public List<Facture> getFacturesByPeriode(String walletCode, LocalDate debut, LocalDate fin) {
        return factureRepository.findByWalletCodeAndDateFactureBetween(walletCode, debut, fin);
    }

    public Facture payFacture(String reference) {
        Facture facture = factureRepository.findByReference(reference)
            .orElseThrow(() -> new IllegalArgumentException("Facture introuvable : " + reference));
        facture.setStatut(FactureStatut.PAYE);
        facture.setDatePaiement(LocalDate.now());
        return factureRepository.save(facture);
    }
}
