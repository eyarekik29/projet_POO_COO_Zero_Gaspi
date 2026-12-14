package com.example.zerogaspi.vue;

import com.example.zerogaspi.model.Beneficiaire;
import com.example.zerogaspi.model.Donateur;
import com.example.zerogaspi.model.Utilisateur;
import com.example.zerogaspi.service.Gestionnaire;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// ECRAN 1 : connexion / inscription
public class LoginView {
    private Stage stage;
    private Gestionnaire gestionnaire = Gestionnaire.getInstance();

    public LoginView(Stage stage) {
        this.stage = stage;
    }

    public void afficher() {
        Label titre = new Label("ZeroGaspi City");
        titre.setStyle("-fx-font-size: 34px; -fx-font-weight: bold; -fx-text-fill: #1F3A5F;");
        Label slogan = new Label("Le réseau anti-gaspillage urbain");
        slogan.setStyle("-fx-font-size: 15px; -fx-font-style: italic; -fx-text-fill: #C9A24B;");

        TextField champNom = new TextField();
        champNom.setPromptText("Nom d'utilisateur");
        PasswordField champMdp = new PasswordField();
        champMdp.setPromptText("Mot de passe");

        Button boutonConnexion = Outils.bouton("Se connecter");
        boutonConnexion.setMaxWidth(Double.MAX_VALUE);

        ComboBox<String> choixRole = new ComboBox<>();
        choixRole.getItems().addAll("Donateur", "Bénéficiaire");
        choixRole.setValue("Donateur");
        Button boutonInscription = Outils.boutonOr("Créer un compte");

        HBox ligneInscription = new HBox(10, new Label("Je suis :"), choixRole, boutonInscription);
        ligneInscription.setAlignment(Pos.CENTER_LEFT);

        Label aide = new Label("Comptes de démonstration (mot de passe 1234) :\n"
                + "Chez Salma, Boulangerie Amine, Association Espoir, Etudiant Sami\n"
                + "Administrateur : admin / admin");
        aide.setStyle("-fx-text-fill: #7A6A4A; -fx-font-size: 12px;");

        boutonConnexion.setOnAction(e -> {
            Utilisateur u = gestionnaire.connecter(champNom.getText(), champMdp.getText());
            if (u == null) {
                Outils.erreur("Nom ou mot de passe incorrect");
            } else {
                Navigation.afficherAccueil(stage, u);
            }
        });

        boutonInscription.setOnAction(e -> {
            try {
                Utilisateur nouveau;
                if (choixRole.getValue().equals("Donateur")) {
                    nouveau = new Donateur(champNom.getText(), champMdp.getText(), "Non renseignée");
                } else {
                    nouveau = new Beneficiaire(champNom.getText(), champMdp.getText(), 1);
                }
                gestionnaire.inscrire(nouveau);
                Outils.info("Compte créé. Vous pouvez vous connecter.");
            } catch (IllegalArgumentException ex) {
                Outils.erreur(ex.getMessage());
            }
        });

        VBox carte = new VBox(12, champNom, champMdp, boutonConnexion, ligneInscription);
        carte.setMaxWidth(380);
        carte.setPadding(new Insets(25));
        carte.setStyle("-fx-background-color: #F5EFE6; -fx-background-radius: 10;"
                + " -fx-border-color: #C9A24B; -fx-border-radius: 10;");

        VBox centre = new VBox(15, titre, slogan, carte, aide);
        centre.setAlignment(Pos.CENTER);

        BorderPane racine = new BorderPane(centre);
        racine.setStyle(Outils.FOND);
        Navigation.afficher(stage, racine);
    }
}

