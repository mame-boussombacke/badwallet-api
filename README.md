# BadWallet Project - Examen Design Pattern L3 S2 2026

## Architecture
- **badwallet-api** (port 8080) : API principale de gestion des portefeuilles
- **payment-service** (port 8081) : Microservice externe de gestion des factures

## Design Patterns Implémentés
| Pattern | Localisation | Rôle |
|---------|-------------|------|
| **Strategy** | `patterns/strategy/` | Calcul des frais de retrait (1%, max 5000 XOF) |
| **Observer** | `patterns/observer/` | Notifications post-transaction (logs, alertes solde bas) |
| **Factory** | `patterns/factory/` | Création centralisée des objets Transaction |

## Lancer les services
```bash
# Terminal 1 - badwallet-api
cd badwallet-api
mvn spring-boot:run

# Terminal 2 - payment-service
cd payment-service
mvn spring-boot:run
```

## Endpoints - badwallet-api (port 8080)
| # | Méthode | URL | Description |
|---|---------|-----|-------------|
| 1.1 | POST | `/api/wallets/seed?numWallets=10&eventsPerWallet=100` | Seeder la BDD (async) |
| 1.2 | POST | `/api/wallets` | Créer un portefeuille |
| 1.3 | GET | `/api/wallets?page=0&size=10` | Lister (paginé) |
| 1.4 | GET | `/api/wallets/{phone}` | Consulter par téléphone |
| 1.5 | GET | `/api/wallets/{phone}/balance` | Solde uniquement |
| 1.6 | POST | `/api/wallets/{id}/deposit` | Dépôt |
| 1.7 | POST | `/api/wallets/withdraw` | Retrait (frais 1%, max 5000) |
| 1.8 | POST | `/api/wallets/transfer` | Transfert entre portefeuilles |
| 1.9 | POST | `/api/wallets/pay` | Paiement facture (via payment-service) |
| 1.10 | POST | `/api/wallets/pay-factures` | Paiement factures spécifiques |
| 1.11 | GET | `/api/wallets/{phone}/transactions` | Historique transactions |

## Endpoints - Proxy (port 8080 → 8081)
| # | Méthode | URL | Description |
|---|---------|-----|-------------|
| 2.2 | GET | `/api/external/factures/{walletCode}/current` | Factures mois en cours |
| 2.3 | GET | `/api/external/factures/{walletCode}/current?unite=WOYAFAL` | Filtrées par service |
| 2.4 | GET | `/api/external/factures/{walletCode}/periode?debut=&fin=` | Sur une période |

## Stratégie Git - Feature Branching (GitFlow)
```
main ← develop ← feature/wallet-seeder
                ← feature/wallet-creation
                ← feature/wallet-listing
                ← feature/wallet-consultation
                ← feature/transaction-deposit
                ← feature/transaction-withdraw
                ← feature/transaction-transfer
                ← feature/payment-services
                ← feature/transaction-history
                ← feature/proxy-factures
```
