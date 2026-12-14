package com.example.zerogaspi.vue;

import com.example.zerogaspi.model.Don;
import com.example.zerogaspi.model.StatutDon;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import java.util.function.Function;

// Petites méthodes utilisées par tous les écrans (couleurs, tableaux, messages)
public class Outils {

    public static final String FOND = "-fx-background-color: #FBF8F2;";
    public static final String BARRE = "-fx-background-color: #1F3A5F;";
    public static final String BOUTON =
            "-fx-background-color: #1F3A5F; -fx-text-fill: white; -fx-font-weight: bold;"
                    + " -fx-background-radius: 6; -fx-cursor: hand;";
    public static final String BOUTON_OR =
            "-fx-background-color: #C9A24B; -fx-text-fill: white; -fx-font-weight: bold;"
                    + " -fx-background-radius: 6; -fx-cursor: hand;";

    public static Label titre(String texte) {
        Label l = new Label(texte);
        l.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1F3A5F;");
        return l;
    }

    public static Label sousTitre(String texte) {
        Label l = new Label(texte);
        l.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #C9A24B;");
        return l;
    }

    public static Button bouton(String texte) {
        Button b = new Button(texte);
        b.setStyle(BOUTON);
        return b;
    }

    public static Button boutonOr(String texte) {
        Button b = new Button(texte);
        b.setStyle(BOUTON_OR);
        return b;
    }

    // Barre bleue en haut de chaque écran
    public static HBox barreHaut(String texte, Button... boutons) {
        Label l = new Label(texte);
        l.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: white;");
        javafx.scene.layout.Region espace = new javafx.scene.layout.Region();
        HBox.setHgrow(espace, javafx.scene.layout.Priority.ALWAYS);
        HBox barre = new HBox(10, l, espace);
        barre.getChildren().addAll(boutons);
        barre.setAlignment(Pos.CENTER_LEFT);
        barre.setPadding(new Insets(12, 20, 12, 20));
        barre.setStyle(BARRE);
        return barre;
    }

    public static void info(String message) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("ZeroGaspi City");
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }

    public static void erreur(String message) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setTitle("Erreur");
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }

    public static String formaterTemps(long minutes) {
        if (minutes <= 0) return "Périmé";
        if (minutes < 60) return minutes + " min";
        if (minutes < 24 * 60) return (minutes / 60) + " h " + (minutes % 60) + " min";
        return (minutes / (24 * 60)) + " j " + ((minutes % (24 * 60)) / 60) + " h";
    }

    // Texte de la colonne "Temps restant" selon l'état du don
    public static String tempsDon(Don d) {
        if (d.getStatut() == StatutDon.EXPIRE) return "Expiré";
        if (d.getStatut() == StatutDon.LIVRE) return "-";
        return formaterTemps(d.getProduit().getTempsRestant());
    }

    public static <T> TableColumn<T, String> colonne(String titre, Function<T, String> valeur) {
        TableColumn<T, String> c = new TableColumn<>(titre);
        c.setCellValueFactory(cd -> new SimpleStringProperty(valeur.apply(cd.getValue())));
        return c;
    }

    // Tableau de dons utilisé par les écrans Donateur et Bénéficiaire
    public static TableView<Don> tableauDons() {
        TableView<Don> table = new TableView<>();
        table.getColumns().add(colonne("N°", d -> String.valueOf(d.getId())));
        table.getColumns().add(colonne("Produit", d -> d.getProduit().getNom()));
        table.getColumns().add(colonne("Type", d -> d.getProduit().getType()));
        table.getColumns().add(colonne("Quantité (kg)", d -> String.valueOf(d.getProduit().getQuantite())));
        table.getColumns().add(colonne("Temps restant", d -> tempsDon(d)));
        table.getColumns().add(colonne("Statut", d -> d.getStatut().toString()));
        table.getColumns().add(colonne("Donateur", d -> d.getDonateur().getNom()));
        table.getColumns().add(colonne("Bénéficiaire",
                d -> d.getBeneficiaire() == null ? "-" : d.getBeneficiaire().getNom()));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        return table;
    }
}
