package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        AncienSystemePaiement ancien =
                new AncienSystemePaiement(1000);

        Paiement paiement = new AdaptateurPaiement(ancien);

        System.out.println("Paiement 200 DH : " + paiement.payer(200));
        System.out.println("Paiement 500 DH : " + paiement.payer(500));
        System.out.println("Paiement 400 DH : " + paiement.payer(400));

                System.out.println("Solde restant : " + ancien.verifierSolde() + " DH");
        Boisson[] boissons = {
                new Cafe(),
                new Lait(new Cafe()),
                new Chocolat(new Cafe()),
                new Chocolat(new Lait(new Cafe())),
                new Sucre(new Chocolat(new Lait(new Cafe())))
        };

        for (Boisson b : boissons) {
            System.out.println(
                    b.description() + " : " + b.cout() + " DH"
            );
        }
        FacadeReservation facade = new FacadeReservation();

        System.out.println("=== RÉSERVATION 1 ===");
        facade.reserverVoyage(1500);

        System.out.println("\n=== RÉSERVATION 2 ===");
        facade.reserverVoyage(-200);
        }
    }

