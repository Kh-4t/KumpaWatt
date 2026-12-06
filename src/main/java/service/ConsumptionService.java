package service;

import model.Appareil;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ConsumptionService {

    // Energie (kWh) = Puissance (W) x heures/jour x jours/mois / 1000
    public double calculerEnergieKwh(double puissanceW, double heuresJour, int joursMois) {
        return puissanceW * heuresJour * joursMois / 1000.0;
    }

    // Cout (FCFA) = energie (kWh) x tarif (FCFA/kWh)
    public double calculerCoutFcfa(double energieKwh, double tarifKwh) {
        return energieKwh * tarifKwh;
    }

    public double calculerEnergieAppareil(Appareil a) {
        return calculerEnergieKwh(a.getPuissanceW(), a.getHeuresJour(), a.getJoursMois());
    }

    public double calculerEnergieMenage(List<Appareil> appareils) {
        double total = 0;
        for (Appareil a : appareils) {
            total += calculerEnergieAppareil(a);
        }
        return total;
    }

    // Retourne 0 si le total est 0
    public double calculerPartPourcent(double energieAppareil, double energieTotale) {
        if (energieTotale <= 0) {
            return 0;
        }
        return energieAppareil / energieTotale * 100.0;
    }

    // Du plus consommateur au moins consommateur
    public List<Appareil> classerParConsommation(List<Appareil> appareils) {
        List<Appareil> copie = new ArrayList<>(appareils);
        copie.sort(Comparator.comparingDouble(this::calculerEnergieAppareil).reversed());
        return copie;
    }
}