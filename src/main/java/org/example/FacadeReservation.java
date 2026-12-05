package org.example;

public class FacadeReservation {

    private final ServiceVol serviceVol;
    private final ServiceHotel serviceHotel;
    private final ServicePaiement servicePaiement;

    public FacadeReservation() {
        serviceVol = new ServiceVol();
        serviceHotel = new ServiceHotel();
        servicePaiement = new ServicePaiement();
    }

    public void reserverVoyage(double montant) {

        if (!serviceVol.verifierDisponibilite()
                || !serviceHotel.verifierDisponibilite()) {

            System.out.println("Erreur : vol ou hôtel indisponible.");
            return;
        }

        if (!servicePaiement.effectuerPaiement(montant)) {
            System.out.println("Erreur : paiement refusé.");
            return;
        }

        serviceVol.reserverVol();
        serviceHotel.reserverHotel();

        System.out.println("Voyage réservé avec succès !");
    }
}