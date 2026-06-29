package com.badwallet.payment.repository;

import com.badwallet.payment.model.Facture;
import com.badwallet.payment.model.FactureStatut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface FactureRepository extends JpaRepository<Facture, Long> {
    List<Facture> findByWalletCodeAndStatut(String walletCode, FactureStatut statut);
    List<Facture> findByWalletCodeAndServiceNameAndStatut(String walletCode, String serviceName, FactureStatut statut);
    List<Facture> findByWalletCodeAndDateFactureBetween(String walletCode, LocalDate debut, LocalDate fin);
    Optional<Facture> findByReference(String reference);
}
