package controller;

import dao.AppareilDAO;
import dao.SimulationDAO;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Appareil;
import model.Simulation;
import service.SimulationService;
import util.Constantes;

import java.util.HashMap;
import java.util.Map;

public class SimulateurController {

    @FXML private ComboBox<Appareil> comboAppareil;
    @FXML private Label labelActuel, labelAvant, labelApres, labelEconomie, labelPiste;
    @FXML private TextField champHeures, champTarif;
    @FXML private TableView<Simulation> tableHistorique;
    @FXML private TableColumn<Simulation, String> colAppareil, colHeures, colAvant, colApres, colEco;

    private final SimulationService service = new SimulationService();
    private final AppareilDAO appareilDAO = new AppareilDAO();
    private final SimulationDAO simulationDAO = new SimulationDAO();
    private final Map<Integer, String> nomsAppareils = new HashMap<>();
    private final int menageId = 1;
    private Simulation derniere;

    @FXML
    public void initialize() {
        champTarif.setText(String.valueOf(Constantes.TARIF_DEFAUT_KWH));

        colAppareil.setCellValueFactory(c -> new SimpleStringProperty(
                nomsAppareils.getOrDefault(c.getValue().getAppareilId(), "?")));
        colHeures.setCellValueFactory(c -> new SimpleStringProperty(String.format("%.1f → %.1f",
                c.getValue().getAnciennesHeures(), c.getValue().getNouvellesHeures())));
        colAvant.setCellValueFactory(c -> new SimpleStringProperty(String.format("%.1f", c.getValue().getEnergieAvant())));
        colApres.setCellValueFactory(c -> new SimpleStringProperty(String.format("%.1f", c.getValue().getEnergieApres())));
        colEco.setCellValueFactory(c -> new SimpleStringProperty(String.format("%.1f", c.getValue().getEconomieKwh())));

        try {
            for (Appareil a : appareilDAO.trouverParMenage(menageId)) {
                comboAppareil.getItems().add(a);
                nomsAppareils.put(a.getId(), a.getNom());
            }
            comboAppareil.setOnAction(e -> {
                Appareil a = comboAppareil.getValue();
                if (a != null) {
                    labelActuel.setText(String.format("Actuellement : %.0f W, %.1f h/jour, %d j/mois",
                            a.getPuissanceW(), a.getHeuresJour(), a.getJoursMois()));
                    champHeures.setText(String.valueOf(a.getHeuresJour()));
                }
            });
            chargerHistorique();
        } catch (Exception e) {
            alerte(Alert.AlertType.ERROR, "Erreur : " + e.getMessage());
        }
    }

    @FXML
    public void simuler() {
        try {
            double heures = Double.parseDouble(champHeures.getText().replace(',', '.'));
            double tarif = Double.parseDouble(champTarif.getText().replace(',', '.'));
            derniere = service.simuler(comboAppareil.getValue(), heures, tarif);

            labelAvant.setText(String.format("Avant : %.1f kWh/mois (%.1f h/jour)",
                    derniere.getEnergieAvant(), derniere.getAnciennesHeures()));
            labelApres.setText(String.format("Après : %.1f kWh/mois (%.1f h/jour)",
                    derniere.getEnergieApres(), derniere.getNouvellesHeures()));

            double pct = service.calculerReductionPourcent(derniere);
            labelEconomie.setText(String.format("Économie : %.1f kWh, %.0f FCFA, %.1f %%",
                    derniere.getEconomieKwh(), service.calculerEconomieFcfa(derniere, tarif), pct));
            labelPiste.setText(pct >= Constantes.SEUIL_ECONOMIE_PCT
                    ? "Piste d'économie intéressante (réduction d'au moins "
                    + (int) Constantes.SEUIL_ECONOMIE_PCT + " %)."
                    : "");
        } catch (NumberFormatException e) {
            alerte(Alert.AlertType.WARNING, "Saisissez des nombres valides pour les heures et le tarif.");
        } catch (IllegalArgumentException e) {
            alerte(Alert.AlertType.WARNING, e.getMessage());
        }
    }

    @FXML
    public void enregistrer() {
        if (derniere == null) {
            alerte(Alert.AlertType.INFORMATION, "Lancez d'abord une simulation.");
            return;
        }
        try {
            simulationDAO.enregistrer(derniere);
            chargerHistorique();
        } catch (Exception e) {
            alerte(Alert.AlertType.ERROR, "Erreur : " + e.getMessage());
        }
    }

    private void chargerHistorique() throws Exception {
        tableHistorique.getItems().setAll(simulationDAO.trouverParMenage(menageId));
    }

    private void alerte(Alert.AlertType type, String message) {
        new Alert(type, message).show();
    }
}