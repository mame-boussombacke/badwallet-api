package com.badwallet.payment.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "factures")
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

    public Facture() {
    }

    public Facture(Long id, String reference, String walletCode, String serviceName,
                   BigDecimal montant, FactureStatut statut, LocalDate dateFacture, LocalDate datePaiement) {
        this.id = id;
        this.reference = reference;
        this.walletCode = walletCode;
        this.serviceName = serviceName;
        this.montant = montant;
        this.statut = statut;
        this.dateFacture = dateFacture;
        this.datePaiement = datePaiement;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public String getWalletCode() { return walletCode; }
    public void setWalletCode(String walletCode) { this.walletCode = walletCode; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public BigDecimal getMontant() { return montant; }
    public void setMontant(BigDecimal montant) { this.montant = montant; }

    public FactureStatut getStatut() { return statut; }
    public void setStatut(FactureStatut statut) { this.statut = statut; }

    public LocalDate getDateFacture() { return dateFacture; }
    public void setDateFacture(LocalDate dateFacture) { this.dateFacture = dateFacture; }

    public LocalDate getDatePaiement() { return datePaiement; }
    public void setDatePaiement(LocalDate datePaiement) { this.datePaiement = datePaiement; }

    @PrePersist
    public void prePersist() {
        if (this.statut == null) this.statut = FactureStatut.IMPAYE;
        if (this.dateFacture == null) this.dateFacture = LocalDate.now();
    }

    public static class Builder {
        private Long id;
        private String reference;
        private String walletCode;
        private String serviceName;
        private BigDecimal montant;
        private FactureStatut statut;
        private LocalDate dateFacture;
        private LocalDate datePaiement;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder reference(String reference) { this.reference = reference; return this; }
        public Builder walletCode(String walletCode) { this.walletCode = walletCode; return this; }
        public Builder serviceName(String serviceName) { this.serviceName = serviceName; return this; }
        public Builder montant(BigDecimal montant) { this.montant = montant; return this; }
        public Builder statut(FactureStatut statut) { this.statut = statut; return this; }
        public Builder dateFacture(LocalDate dateFacture) { this.dateFacture = dateFacture; return this; }
        public Builder datePaiement(LocalDate datePaiement) { this.datePaiement = datePaiement; return this; }

        public Facture build() {
            return new Facture(id, reference, walletCode, serviceName, montant, statut, dateFacture, datePaiement);
        }
    }
}
