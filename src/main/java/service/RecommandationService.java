package service;

import model.Appareil;
import model.budget;
import model.Recommandation;
import util.Constantes;

import java.util.ArrayList;
import java.util.List;

public class RecommandationService {

    private static final double HEURES_ELEVEES = 20;   // seuil indicatif

    private final ConsumptionService consommation = new ConsumptionService();
    private final AlerteService alerteService = new AlerteService();

    public List<Recommandation> generer(List<Appareil> appareils, double tarifKwh, budget budget) {
        List<Recommandation> liste = new ArrayList<>();
        if (appareils == null || appareils.isEmpty()) {
            return liste;
        }
        int menageId = appareils.get(0).getMenageId();
        double total = consommation.calculerEnergieMenage(appareils);

        // Règle 1 : poste majeur (> 30 %)
        for (Appareil a : appareils) {
            double part = consommation.calculerPartPourcent(consommation.calculerEnergieAppareil(a), total);
            if (part > Constantes.SEUIL_POSTE_MAJEUR_PCT) {
                liste.add(new Recommandation(menageId, a.getId(),
                        String.format("%s représente %.0f %% de votre consommation : c'est un poste majeur. "
                                + "Vérifiez sa durée d'usage.", a.getNom(), part), "HAUTE"));
            }
        }

        // Règle 2 : durée très élevée (sauf froid)
        for (Appareil a : appareils) {
            boolean continu = "Froid".equalsIgnoreCase(a.getCategorie());
            if (!continu && a.getHeuresJour() >= HEURES_ELEVEES) {
                liste.add(new Recommandation(menageId, a.getId(),
                        a.getNom() + " est déclaré à " + a.getHeuresJour()
                                + " h/jour : vérifiez cette valeur et vos habitudes.", "MOYENNE"));
            }
        }

        // Règles 3 et 4 : budget
        if (budget != null) {
            double cout = consommation.calculerCoutFcfa(total, tarifKwh);
            switch (alerteService.evaluerBudget(cout, budget.getBudgetFcfa(), budget.getSeuilAlertePct())) {
                case DEPASSEMENT:
                    liste.add(new Recommandation(menageId, null,
                            String.format("Budget dépassé : %.0f FCFA estimés pour %.0f FCFA prévus.",
                                    cout, budget.getBudgetFcfa()), "HAUTE"));
                    break;
                case VIGILANCE:
                    liste.add(new Recommandation(menageId, null,
                            "Vous approchez de votre budget mensuel.", "MOYENNE"));
                    break;
                default:
                    break;
            }
        }
        return liste;
    }
}