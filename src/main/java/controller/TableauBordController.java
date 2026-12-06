package controller;

import dao.AppareilDAO;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.Appareil;
import service.ConsumptionService;
import util.Constantes;
import util.Validateur;

import java.util.List;

public class TableauBordController {

    @FXML private TextField champTarif;
    @FXML private Label labelTotal;
    @FXML private TableView<Appareil> tableau;
    @FXML private TableColumn<Appareil, String> colNom, colKwh, colPart, colCout;
    @FXML private BarChart<String, Number> graphique;

    private final ConsumptionService service = new ConsumptionService();
    private final AppareilDAO appareilDAO = new AppareilDAO();
    private final int menageId = 1;

    @FXML
    public void initialize() {
        champTarif.setText(String.valueOf(Constantes.TARIF_DEFAUT_KWH));
        colNom.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNom()));
        colKwh.setCellValueFactory(c -> new SimpleStringProperty(
                String.format("%.1f", service.calculerEnergieAppareil(c.getValue()))));
        colPart.setCellValueFactory(c -> new SimpleStringProperty(String.format("%.1f",
                service.calculerPartPourcent(service.calculerEnergieAppareil(c.getValue()), totalActuel()))));
        colCout.setCellValueFactory(c -> new SimpleStringProperty(String.format("%.0f",
                service.calculerCoutFcfa(service.calculerEnergieAppareil(c.getValue()), tarif()))));
        recalculer();
    }

    private double totalActuel() {
        return service.calculerEnergieMenage(tableau.getItems());
    }

    private double tarif() {
        try {
            double t = Double.parseDouble(champTarif.getText().replace(',', '.'));
            Validateur.verifierTarif(t);
            return t;
        } catch (Exception e) {
            return Constantes.TARIF_DEFAUT_KWH;
        }
    }

    @FXML
    public void recalculer() {
        try {
            Validateur.verifierTarif(Double.parseDouble(champTarif.getText().replace(',', '.')));
        } catch (Exception e) {
            new Alert(Alert.AlertType.WARNING,
                    "Tarif invalide : saisissez un nombre positif ou nul.").show();
            return;
        }
        try {
            List<Appareil> classes = service.classerParConsommation(appareilDAO.trouverParMenage(menageId));
            tableau.getItems().setAll(classes);

            double total = service.calculerEnergieMenage(classes);
            labelTotal.setText(String.format("Total : %.1f kWh/mois  |  Coût estimé : %.0f FCFA",
                    total, service.calculerCoutFcfa(total, tarif())));

            XYChart.Series<String, Number> serie = new XYChart.Series<>();
            for (Appareil a : classes) {
                serie.getData().add(new XYChart.Data<>(a.getNom(), service.calculerEnergieAppareil(a)));
            }
            graphique.getData().setAll(serie);
            graphique.setLegendVisible(false);
            tableau.refresh();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Erreur : " + e.getMessage()).show();
        }
    }
}