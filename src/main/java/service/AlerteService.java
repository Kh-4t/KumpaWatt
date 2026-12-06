package service;

import model.NiveauAlerte;

public class AlerteService {

    public NiveauAlerte evaluerBudget(double coutEstime, double budgetFcfa, double seuilPct) {
        if (budgetFcfa <= 0) {
            return NiveauAlerte.AUCUNE;
        }
        if (coutEstime >= budgetFcfa) {
            return NiveauAlerte.DEPASSEMENT;
        }
        if (coutEstime >= budgetFcfa * seuilPct / 100.0) {
            return NiveauAlerte.VIGILANCE;
        }
        return NiveauAlerte.AUCUNE;
    }

    public String message(NiveauAlerte niveau) {
        switch (niveau) {
            case DEPASSEMENT: return "Budget dépassé.";
            case VIGILANCE:   return "Vous approchez de votre budget.";
            default:          return "Budget respecté.";
        }
    }
}