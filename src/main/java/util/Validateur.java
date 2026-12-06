package util;

import model.Appareil;

public class Validateur {

    public static void verifierAppareil(Appareil a) {
        if (a == null) {
            throw new IllegalArgumentException("Appareil manquant.");
        }
        if (a.getNom() == null || a.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'appareil est obligatoire.");
        }
        if (a.getPuissanceW() <= 0) {
            throw new IllegalArgumentException("La puissance doit être strictement positive.");
        }
        if (a.getHeuresJour() < 0 || a.getHeuresJour() > 24) {
            throw new IllegalArgumentException("Les heures par jour doivent être comprises entre 0 et 24.");
        }
        if (a.getJoursMois() < 0 || a.getJoursMois() > 31) {
            throw new IllegalArgumentException("Les jours par mois doivent être compris entre 0 et 31.");
        }
    }

    public static void verifierTarif(double tarifKwh) {
        if (tarifKwh < 0) {
            throw new IllegalArgumentException("Le tarif ne peut pas être négatif.");
        }
    }

    public static void verifierBudget(double budgetFcfa) {
        if (budgetFcfa < 0) {
            throw new IllegalArgumentException("Le budget ne peut pas être négatif.");
        }
    }

    private Validateur() {}
}