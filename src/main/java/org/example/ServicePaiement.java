package org.example;

public class ServicePaiement {

    public boolean effectuerPaiement(double montant) {
        if (montant <= 0) {
            return false;
        }

        System.out.println("Paiement de " + montant + " DH effectué.");
        return true;
    }
}