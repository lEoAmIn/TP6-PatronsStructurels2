package org.example;

public class AncienSystemePaiement {
    private double solde;

    public AncienSystemePaiement(double solde) {
        this.solde = solde;
    }

    public boolean effectuerPaiement(double somme) {
        if (somme <= 0 || somme > solde) {
            return false;
        }

        solde -= somme;
        return true;
    }

    public double verifierSolde() {
        return solde;
    }
}
