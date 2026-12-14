package com.example.zerogaspi.vue;

import com.example.zerogaspi.model.Don;
import com.example.zerogaspi.model.Donateur;
import com.example.zerogaspi.service.Gestionnaire;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// ECRAN 2 : espace donateur (publier un don et suivre ses dons)
public class DonateurView {
    private Stage stage;
    private Donateur donateur;
    private Gestionnaire gestionnaire = Gestionnaire.getInstance();
    private TableView<Don> tableau = Outils.tableauDons();

    public DonateurView(Stage stage, Donateur donateur) {
        this.stage = stage;
        this.donateur = donateur;
    }

    public void afficher() {
        Button boutonBilan = Outils.boutonOr("Bilan d'impact");
        Button boutonQuitter = Outils.boutonOr("Déconnexion");
        boutonBilan.setOnAction(e -> new BilanView(stage, donateur).afficher());
        boutonQuitter.setOnAction(e -> new LoginView(stage).afficher());

        // ----- Formulaire de publication -----
        ComboBox<String> choixType = new ComboBox<>();
        choixType.getItems().addAll("Frais", "Cuisiné", "Sec");
        choixType.setValue("Frais");
        TextField champNom = new TextField();
        champNom.setPromptText("Nom du produit");
        TextField champQuantite = new TextField();
        champQuantite.setPromptText("Quantité en kg");
        TextField champDuree = new TextField();
        champDuree.setPromptText("Durée avant péremption (minutes)");

        Button boutonPublier = Outils.bouton("Publier le don");
        boutonPublier.setMaxWidth(Double.MAX_VALUE);
        boutonPublier.setOnAction(e -> {
            try {
                double quantite = Double.parseDouble(champQuantite.getText().replace(',', '.'));
                long duree = Long.parseLong(champDuree.getText().trim());
                gestionnaire.publierDon(donateur, choixType.getValue(),
                        champNom.getText(), quantite, duree);
                champNom.clear();
                champQuantite.clear();
                champDuree.clear();
                actualiser();
            } catch (NumberFormatException ex) {
                Outils.erreur("La quantité et la durée doivent être des nombres");
            } catch (IllegalArgumentException ex) {
                Outils.erreur(ex.getMessage());
            }
        });

        Label aide = new Label("Astuce : 1440 minutes = 1 jour.\nUn plat cuisiné est retiré\n10 min avant sa limite.");
        aide.setStyle("-fx-text-fill: #7A6A4A; -fx-font-size: 12px;");

        VBox formulaire = new VBox(10,
                Outils.sousTitre("Publier un don"),
                new Label("Type de produit"), choixType,
                champNom, champQuantite, champDuree,
                boutonPublier, aide);
        formulaire.setPadding(new Insets(15));
        formulaire.setPrefWidth(260);
        formulaire.setStyle("-fx-background-color: #F5EFE6; -fx-background-radius: 10;");

        // ----- Tableau des dons -----
        Button boutonActualiser = Outils.bouton("Actualiser");
        boutonActualiser.setOnAction(e -> actualiser());
        VBox zoneTableau = new VBox(10, Outils.sousTitre("Mes dons"), tableau, boutonActualiser);
        VBox.setVgrow(tableau, javafx.scene.layout.Priority.ALWAYS);

        BorderPane contenu = new BorderPane();
        contenu.setLeft(formulaire);
        contenu.setCenter(zoneTableau);
        BorderPane.setMargin(zoneTableau, new Insets(0, 0, 0, 15));
        contenu.setPadding(new Insets(15));

        BorderPane racine = new BorderPane();
        racine.setTop(Outils.barreHaut("Espace donateur : " + donateur.getNom(), boutonBilan, boutonQuitter));
        racine.setCenter(contenu);
        racine.setStyle(Outils.FOND);

        actualiser();
        Navigation.afficher(stage, racine);
    }

    private void actualiser() {
        gestionnaire.verifierPeremptions();
        tableau.setItems(FXCollections.observableArrayList(gestionnaire.donsDuDonateur(donateur)));
        tableau.refresh();
    }
}

