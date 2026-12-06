package service;

import model.Appareil;
import model.Simulation;

import java.time.YearMonth;

public class SimulationService {

    private final ConsumptionService consommation = new ConsumptionService();

    // Ne modifie jamais l'appareil
    public Simulation simuler(Appareil a, double nouvellesHeures, double tarifKwh) {
        if (a == null) {
            throw new IllegalArgumentException("Aucun appareil sélectionné.");
        }
        if (nouvellesHeures < 0 || nouvellesHeures > 24) {
            throw new IllegalArgumentException("Les heures par jour doivent être comprises entre 0 et 24.");
        }
        if (tarifKwh < 0) {
            throw new IllegalArgumentException("Le tarif ne peut pas être négatif.");
        }

        double avant = consommation.calculerEnergieAppareil(a);
        double apres = consommation.calculerEnergieKwh(a.getPuissanceW(), nouvellesHeures, a.getJoursMois());

        Simulation s = new Simulation();
        s.setAppareilId(a.getId());
        s.setPeriode(YearMonth.now().toString());
        s.setAnciennesHeures(a.getHeuresJour());
        s.setNouvellesHeures(nouvellesHeures);
        s.setEnergieAvant(avant);
        s.setEnergieApres(apres);
        s.setEconomieKwh(avant - apres);
        return s;
    }

    public double calculerEconomieFcfa(Simulation s, double tarifKwh) {
        return s.getEconomieKwh() * tarifKwh;
    }

    // 0 si l'énergie avant est nulle
    public double calculerReductionPourcent(Simulation s) {
        if (s.getEnergieAvant() <= 0) {
            return 0;
        }
        return s.getEconomieKwh() / s.getEnergieAvant() * 100.0;
    }
}