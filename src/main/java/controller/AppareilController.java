package controller;

import dao.AppareilDAO;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Appareil;

public class AppareilController {

    @FXML private TableView<Appareil> tableau;
    @FXML private TableColumn<Appareil, String> colNom, colCategorie, colPuissance, colHeures, colJours;
    @FXML private TextField champNom, champPuissance, champHeures, champJours;
    @FXML private ComboBox<String> comboCategorie;

    private final AppareilDAO dao = new AppareilDAO();
    private final int menageId = 1;

    @FXML
    public void initialize() {
        comboCategorie.getItems().addAll("Froid", "Climatisation", "Éclairage",
                "Divertissement", "Entretien", "Cuisine", "Autre");

        colNom.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNom()));
        colCategorie.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getCategorie() == null ? "" : c.getValue().getCategorie()));
        colPuissance.setCellValueFactory(c -> new SimpleStringProperty(
                String.valueOf(c.getValue().getPuissanceW())));
        colHeures.setCellValueFactory(c -> new SimpleStringProperty(
                String.valueOf(c.getValue().getHeuresJour())));
        colJours.setCellValueFactory(c -> new SimpleStringProperty(
                String.valueOf(c.getValue().getJoursMois())));

        tableau.getSelectionModel().selectedItemProperty().addListener((obs, ancien, a) -> {
            if (a != null) {
                champNom.setText(a.getNom());
                comboCategorie.setValue(a.getCategorie());
                champPuissance.setText(String.valueOf(a.getPuissanceW()));
                champHeures.setText(String.valueOf(a.getHeuresJour()));
                champJours.setText(String.valueOf(a.getJoursMois()));
            }
        });
        charger();
    }

    @FXML
    public void ajouter() {
        try {
            dao.ajouter(lireFormulaire());
            charger();
            vider();
        } catch (NumberFormatException e) {
            message(Alert.AlertType.WARNING, "Saisissez des nombres valides.");
        } catch (IllegalArgumentException e) {
            message(Alert.AlertType.WARNING, e.getMessage());
        } catch (Exception e) {
            message(Alert.AlertType.ERROR, "Erreur : " + e.getMessage());
        }
    }

    @FXML
    public void modifier() {
        Appareil selection = tableau.getSelectionModel().getSelectedItem();
        if (selection == null) {
            message(Alert.AlertType.INFORMATION, "Sélectionnez d'abord un appareil.");
            return;
        }
        try {
            Appareil a = lireFormulaire();
            a.setId(selection.getId());
            dao.modifier(a);
            charger();
            vider();
        } catch (NumberFormatException e) {
            message(Alert.AlertType.WARNING, "Saisissez des nombres valides.");
        } catch (IllegalArgumentException e) {
            message(Alert.AlertType.WARNING, e.getMessage());
        } catch (Exception e) {
            message(Alert.AlertType.ERROR, "Erreur : " + e.getMessage());
        }
    }

    @FXML
    public void supprimer() {
        Appareil selection = tableau.getSelectionModel().getSelectedItem();
        if (selection == null) {
            message(Alert.AlertType.INFORMATION, "Sélectionnez d'abord un appareil.");
            return;
        }
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION,
                "Supprimer « " + selection.getNom() + " » ?", ButtonType.YES, ButtonType.NO);
        confirmation.showAndWait().ifPresent(reponse -> {
            if (reponse == ButtonType.YES) {
                try {
                    dao.supprimer(selection.getId());
                    charger();
                    vider();
                } catch (Exception e) {
                    message(Alert.AlertType.ERROR, "Erreur : " + e.getMessage());
                }
            }
        });
    }

    @FXML
    public void vider() {
        champNom.clear();
        champPuissance.clear();
        champHeures.clear();
        champJours.clear();
        comboCategorie.setValue(null);
        tableau.getSelectionModel().clearSelection();
    }

    private Appareil lireFormulaire() {
        return new Appareil(
                menageId,
                champNom.getText().trim(),
                comboCategorie.getValue(),
                Double.parseDouble(champPuissance.getText().trim().replace(',', '.')),
                Double.parseDouble(champHeures.getText().trim().replace(',', '.')),
                Integer.parseInt(champJours.getText().trim()));
    }

    private void charger() {
        try {
            tableau.getItems().setAll(dao.trouverParMenage(menageId));
        } catch (Exception e) {
            message(Alert.AlertType.ERROR, "Erreur : " + e.getMessage());
        }
    }

    private void message(Alert.AlertType type, String texte) {
        new Alert(type, texte).show();
    }
}