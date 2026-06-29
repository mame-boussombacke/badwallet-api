#!/bin/bash
# ============================================================
# SCRIPT: Pousser BadWallet sur GitHub
# Exécute ce script depuis le dossier badwallet-project
# ============================================================

GITHUB_USERNAME="mame-boussombacke"   # <-- Ton username GitHub
REPO_NAME="badwallet-design-pattern"   # <-- Nom du repo (à créer sur GitHub d'abord)

echo "=== CONFIGURATION GIT ==="
git config --global user.email "ton-email@example.com"   # <-- Ton email GitHub
git config --global user.name "Mame"

echo "=== AJOUT DU REMOTE ==="
git remote add origin https://github.com/$GITHUB_USERNAME/$REPO_NAME.git
# OU avec SSH:
# git remote add origin git@github.com:$GITHUB_USERNAME/$REPO_NAME.git

echo "=== PUSH MAIN ==="
git push -u origin main

echo "=== PUSH DEVELOP ==="
git push origin develop

echo "=== PUSH TOUTES LES BRANCHES FEATURE ==="
git push origin feature/wallet-seeder
git push origin feature/wallet-creation
git push origin feature/wallet-listing
git push origin feature/wallet-consultation
git push origin feature/transaction-deposit
git push origin feature/transaction-withdraw
git push origin feature/transaction-transfer
git push origin feature/payment-services
git push origin feature/transaction-history
git push origin feature/proxy-factures

echo "=== PUSH TAG v1.0.0 ==="
git push origin v1.0.0

echo ""
echo "✅ Tout est poussé ! Vérifie sur : https://github.com/$GITHUB_USERNAME/$REPO_NAME"
