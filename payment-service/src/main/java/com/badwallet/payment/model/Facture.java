package com.badwallet.payment.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "factures")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Facture {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String reference;

    @Column(nullable = false)
    private String walletCode;

    @Column(nullable = false)
    private String serviceName;

    @Column(nullable = false)
    private BigDecimal montant;

    @Enumerated(EnumType.STRING)
    private FactureStatut statut;

    private LocalDate dateFacture;
    private LocalDate datePaiement;

    @PrePersist
    public void prePersist() {
        if (this.statut == null) this.statut = FactureStatut.IMPAYE;
        if (this.dateFacture == null) this.dateFacture = LocalDate.now();
    }
}
