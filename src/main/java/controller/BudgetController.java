package controller;

import dao.AppareilDAO;
import dao.BudgetDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import model.Appareil;
import model.budget;
import model.NiveauAlerte;
import model.Recommandation;
import service.AlerteService;
import service.ConsumptionService;
import service.RecommandationService;
import util.Constantes;

import java.time.YearMonth;
import java.util.List;

public class BudgetController {

    @FXML private TextField champBudget, champSeuil, champTarif;
    @FXML private Label labelCout, labelAlerte;
    @FXML private ListView<String> listeRecommandations;

    private final AppareilDAO appareilDAO = new AppareilDAO();
    private final BudgetDAO budgetDAO = new BudgetDAO();
    private final ConsumptionService consommation = new ConsumptionService();
    private final AlerteService alerteService = new AlerteService();
    private final RecommandationService recommandationService = new RecommandationService();

    private final int menageId = 1;
    private final String periode = YearMonth.now().toString();

    @FXML
    public void initialize() {
        champSeuil.setText(String.valueOf(Constantes.SEUIL_VIGILANCE_PCT));
        champTarif.setText(String.valueOf(Constantes.TARIF_DEFAUT_KWH));
        try {
            budget b = budgetDAO.trouverParMenageEtPeriode(menageId, periode);
            if (b != null) {
                champBudget.setText(String.valueOf(b.getBudgetFcfa()));
                champSeuil.setText(String.valueOf(b.getSeuilAlertePct()));
                champTarif.setText(String.valueOf(b.getTarifKwh()));
                evaluer(b);
            }
        } catch (Exception e) {
            alerte(Alert.AlertType.ERROR, "Erreur : " + e.getMessage());
        }
    }

    @FXML
    public void enregistrerEtEvaluer() {
        try {
            budget b = new budget();
            b.setMenageId(menageId);
            b.setPeriode(periode);
            b.setBudgetFcfa(lire(champBudget));
            b.setSeuilAlertePct(lire(champSeuil));
            b.setTarifKwh(lire(champTarif));
            if (b.getSeuilAlertePct() < 0 || b.getSeuilAlertePct() > 100) {
                throw new IllegalArgumentException("Le seuil doit être compris entre 0 et 100.");
            }
            budgetDAO.enregistrer(b);
            evaluer(b);
        } catch (NumberFormatException e) {
            alerte(Alert.AlertType.WARNING, "Saisissez des nombres valides.");
        } catch (IllegalArgumentException e) {
            alerte(Alert.AlertType.WARNING, e.getMessage());
        } catch (Exception e) {
            alerte(Alert.AlertType.ERROR, "Erreur : " + e.getMessage());
        }
    }

    private void evaluer(budget b) throws Exception {
        List<Appareil> appareils = appareilDAO.trouverParMenage(menageId);
        double total = consommation.calculerEnergieMenage(appareils);
        double cout = consommation.calculerCoutFcfa(total, b.getTarifKwh());

        labelCout.setText(String.format(
                "Consommation estimée : %.1f kWh  |  Coût estimé : %.0f FCFA  |  Budget : %.0f FCFA",
                total, cout, b.getBudgetFcfa()));

        NiveauAlerte niveau = alerteService.evaluerBudget(cout, b.getBudgetFcfa(), b.getSeuilAlertePct());
        labelAlerte.setText(alerteService.message(niveau));
        labelAlerte.setStyle("-fx-font-weight: bold; -fx-font-size: 15px; -fx-text-fill: " + couleur(niveau) + ";");

        List<Recommandation> recos = recommandationService.generer(appareils, b.getTarifKwh(), b);
        listeRecommandations.getItems().clear();
        if (recos.isEmpty()) {
            listeRecommandations.getItems().add("Aucune recommandation pour le moment.");
        }
        for (Recommandation r : recos) {
            listeRecommandations.getItems().add("[" + r.getPriorite() + "] " + r.getMessage());
        }
    }

    private String couleur(NiveauAlerte n) {
        switch (n) {
            case DEPASSEMENT: return "#c0392b";
            case VIGILANCE:   return "#e67e22";
            default:          return "#1b7a3a";
        }
    }

    private double lire(TextField champ) {
        return Double.parseDouble(champ.getText().trim().replace(',', '.'));
    }

    private void alerte(Alert.AlertType type, String message) {
        new Alert(type, message).show();
    }
}