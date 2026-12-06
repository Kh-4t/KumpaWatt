package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.layout.StackPane;

public class MenuController {

    @FXML private StackPane zoneContenu;

    @FXML
    public void initialize() {
        ouvrirTableauBord();
    }

    @FXML public void ouvrirAppareils()   { charger("/fxml/appareils.fxml", "Appareils"); }
    @FXML public void ouvrirTableauBord() { charger("/fxml/tableau_bord.fxml", "Tableau de bord"); }
    @FXML public void ouvrirBudget()      { charger("/fxml/budget.fxml", "Budget"); }
    @FXML public void ouvrirSimulateur()  { charger("/fxml/simulateur.fxml", "Simulateur"); }

    private void charger(String chemin, String nomEcran) {
        try {
            if (getClass().getResource(chemin) == null) {
                new Alert(Alert.AlertType.INFORMATION,
                        "L'écran « " + nomEcran + " » n'est pas encore disponible.").show();
                return;
            }
            Node vue = FXMLLoader.load(getClass().getResource(chemin));
            zoneContenu.getChildren().setAll(vue);
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR,
                    "Impossible d'ouvrir " + nomEcran + " : " + e.getMessage()).show();
        }
    }
}