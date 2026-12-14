package com.example.zerogaspi.vue;

import com.example.zerogaspi.model.Utilisateur;
import com.example.zerogaspi.model.Valorisation;
import com.example.zerogaspi.service.Gestionnaire;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// ECRAN 4 : bilan d'impact et valorisation (accessible aussi à l'administrateur)
public class BilanView {
    private Stage stage;
    private Utilisateur utilisateur;
    private Gestionnaire gestionnaire = Gestionnaire.getInstance();

    private Label labelSauves = new Label();
    private Label labelValorises = new Label();
    private Label labelEnCours = new Label();
    private Label labelCo2 = new Label();
    private Label labelNbDons = new Label();
    private PieChart graphique = new PieChart();
    private TableView<Valorisation> tableauValorisations = new TableView<>();

    public BilanView(Stage stage, Utilisateur utilisateur) {
        this.stage = stage;
        this.utilisateur = utilisateur;
    }

    public void afficher() {
        Button boutonRetour = Outils.boutonOr("Retour");
        boutonRetour.setOnAction(e -> Navigation.afficherAccueil(stage, utilisateur));
        Button boutonQuitter = Outils.boutonOr("Déconnexion");
        boutonQuitter.setOnAction(e -> new LoginView(stage).afficher());

        // L'administrateur n'a pas d'autre écran : pas de bouton Retour pour lui
        HBox barre;
        if (utilisateur.getRole().equals("Administrateur")) {
            barre = Outils.barreHaut("Tableau de bord administrateur", boutonQuitter);
        } else {
            barre = Outils.barreHaut("Bilan d'impact", boutonRetour, boutonQuitter);
        }

        for (Label l : new Label[]{labelSauves, labelValorises, labelEnCours, labelCo2, labelNbDons}) {
            l.setStyle("-fx-font-size: 15px; -fx-text-fill: #1F3A5F;");
        }
        labelCo2.setStyle("-fx-font-size: 17px; -fx-font-weight: bold; -fx-text-fill: #C9A24B;");

        Button boutonVerifier = Outils.bouton("Vérifier les péremptions");
        boutonVerifier.setOnAction(e -> {
            int nb = gestionnaire.verifierPeremptions();
            actualiser();
            Outils.info(nb + " don(s) expiré(s) envoyé(s) en valorisation.");
        });

        VBox stats = new VBox(10, Outils.sousTitre("Chiffres clés"),
                labelNbDons, labelSauves, labelEnCours, labelValorises, labelCo2, boutonVerifier);
        stats.setPadding(new Insets(15));
        stats.setPrefWidth(300);
        stats.setStyle("-fx-background-color: #F5EFE6; -fx-background-radius: 10;");

        graphique.setTitle("Répartition de la nourriture (kg)");
        graphique.setLegendVisible(true);

        tableauValorisations.getColumns().add(Outils.<Valorisation>colonne("Produit",
                v -> v.getProduit().getNom()));
        tableauValorisations.getColumns().add(Outils.<Valorisation>colonne("Quantité (kg)",
                v -> String.valueOf(v.getProduit().getQuantite())));
        tableauValorisations.getColumns().add(Outils.<Valorisation>colonne("Filière",
                v -> v.getFiliere()));
        tableauValorisations.getColumns().add(Outils.<Valorisation>colonne("Rendement",
                v -> String.format("%.1f %s", v.calculerRendement(), v.getUnite())));
        tableauValorisations.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableauValorisations.setPrefHeight(180);

        VBox droite = new VBox(10, graphique, Outils.sousTitre("Produits valorisés"), tableauValorisations);
        VBox.setVgrow(graphique, javafx.scene.layout.Priority.ALWAYS);

        BorderPane contenu = new BorderPane();
        contenu.setLeft(stats);
        contenu.setCenter(droite);
        BorderPane.setMargin(droite, new Insets(0, 0, 0, 15));
        contenu.setPadding(new Insets(15));

        BorderPane racine = new BorderPane();
        racine.setTop(barre);
        racine.setCenter(contenu);
        racine.setStyle(Outils.FOND);

        actualiser();
        Navigation.afficher(stage, racine);
    }

    private void actualiser() {
        gestionnaire.verifierPeremptions();
        labelNbDons.setText("Dons publiés : " + gestionnaire.nombreDons());
        labelSauves.setText(String.format("Nourriture sauvée (livrée) : %.1f kg", gestionnaire.kgSauves()));
        labelEnCours.setText(String.format("En cours (publiée ou réservée) : %.1f kg", gestionnaire.kgEnCours()));
        labelValorises.setText(String.format("Valorisée (périmée) : %.1f kg", gestionnaire.kgValorises()));
        labelCo2.setText(String.format("CO2 évité : %.1f kg", gestionnaire.co2Evite()));

        graphique.setData(FXCollections.observableArrayList(
                new PieChart.Data("Sauvée", gestionnaire.kgSauves()),
                new PieChart.Data("En cours", gestionnaire.kgEnCours()),
                new PieChart.Data("Valorisée", gestionnaire.kgValorises())));

        tableauValorisations.setItems(FXCollections.observableArrayList(gestionnaire.getValorisations()));
    }
}

