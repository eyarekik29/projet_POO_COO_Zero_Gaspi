package com.example.zerogaspi.vue;

import com.example.zerogaspi.model.Beneficiaire;
import com.example.zerogaspi.model.Donateur;
import com.example.zerogaspi.model.Utilisateur;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Navigation {

    // Affiche un écran dans la fenêtre en gardant sa taille
    public static void afficher(Stage stage, Parent racine) {
        double largeur = 1050;
        double hauteur = 680;
        if (stage.getScene() != null) {
            largeur = stage.getScene().getWidth();
            hauteur = stage.getScene().getHeight();
        }
        stage.setScene(new Scene(racine, largeur, hauteur));
    }

    // Ouvre l'écran d'accueil correspondant au type d'utilisateur
    public static void afficherAccueil(Stage stage, Utilisateur u) {
        if (u instanceof Donateur) {
            new DonateurView(stage, (Donateur) u).afficher();
        } else if (u instanceof Beneficiaire) {
            new BeneficiaireView(stage, (Beneficiaire) u).afficher();
        } else {
            new BilanView(stage, u).afficher();   // administrateur
        }
    }
}
