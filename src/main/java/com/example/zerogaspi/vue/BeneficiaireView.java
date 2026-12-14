package com.example.zerogaspi.vue;

import com.example.zerogaspi.model.Beneficiaire;
import com.example.zerogaspi.model.Don;
import com.example.zerogaspi.service.Gestionnaire;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

// ECRAN 3 : espace bénéficiaire (réserver un don et confirmer la livraison)
public class BeneficiaireView {
    private Stage stage;
    private Beneficiaire beneficiaire;
    private Gestionnaire gestionnaire = Gestionnaire.getInstance();
    private TableView<Don> tableauDisponibles = Outils.tableauDons();
    private TableView<Don> tableauMesDons = Outils.tableauDons();

    public BeneficiaireView(Stage stage, Beneficiaire beneficiaire) {
        this.stage = stage;
        this.beneficiaire = beneficiaire;
    }

    public void afficher() {
        Button boutonBilan = Outils.boutonOr("Bilan d'impact");
        Button boutonQuitter = Outils.boutonOr("Déconnexion");
        boutonBilan.setOnAction(e -> new BilanView(stage, beneficiaire).afficher());
        boutonQuitter.setOnAction(e -> new LoginView(stage).afficher());

        Button boutonReserver = Outils.bouton("Réserver le don sélectionné");
        boutonReserver.setOnAction(e -> {
            Don choisi = tableauDisponibles.getSelectionModel().getSelectedItem();
            if (choisi == null) {
                Outils.erreur("Sélectionnez d'abord un don dans la liste");
                return;
            }
            try {
                gestionnaire.reserver(choisi, beneficiaire);
                actualiser();
            } catch (IllegalStateException ex) {
                Outils.erreur(ex.getMessage());
                actualiser();
            }
        });

        Button boutonLivre = Outils.bouton("Marquer comme livré");
        boutonLivre.setOnAction(e -> {
            Don choisi = tableauMesDons.getSelectionModel().getSelectedItem();
            if (choisi == null) {
                Outils.erreur("Sélectionnez d'abord un don dans « Mes réservations »");
                return;
            }
            try {
                gestionnaire.livrer(choisi);
                actualiser();
            } catch (IllegalStateException ex) {
                Outils.erreur(ex.getMessage());
            }
        });

        Button boutonActualiser = Outils.boutonOr("Actualiser");
        boutonActualiser.setOnAction(e -> actualiser());

        HBox actionsHaut = new HBox(10, boutonReserver, boutonActualiser);
        VBox blocHaut = new VBox(8, Outils.sousTitre("Dons disponibles"), tableauDisponibles, actionsHaut);
        VBox blocBas = new VBox(8, Outils.sousTitre("Mes réservations"), tableauMesDons, boutonLivre);
        VBox.setVgrow(tableauDisponibles, javafx.scene.layout.Priority.ALWAYS);
        VBox.setVgrow(tableauMesDons, javafx.scene.layout.Priority.ALWAYS);
        VBox.setVgrow(blocHaut, javafx.scene.layout.Priority.ALWAYS);
        VBox.setVgrow(blocBas, javafx.scene.layout.Priority.ALWAYS);

        VBox contenu = new VBox(15, blocHaut, blocBas);
        contenu.setPadding(new Insets(15));

        BorderPane racine = new BorderPane();
        racine.setTop(Outils.barreHaut("Espace bénéficiaire : " + beneficiaire.getNom(), boutonBilan, boutonQuitter));
        racine.setCenter(contenu);
        racine.setStyle(Outils.FOND);

        actualiser();
        Navigation.afficher(stage, racine);
    }

    private void actualiser() {
        gestionnaire.verifierPeremptions();
        tableauDisponibles.setItems(FXCollections.observableArrayList(gestionnaire.donsDisponibles()));
        tableauMesDons.setItems(FXCollections.observableArrayList(gestionnaire.donsDuBeneficiaire(beneficiaire)));
        tableauDisponibles.refresh();
        tableauMesDons.refresh();
    }
}

