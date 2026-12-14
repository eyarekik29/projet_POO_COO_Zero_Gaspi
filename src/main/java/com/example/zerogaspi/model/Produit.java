package com.example.zerogaspi.model;

import com.example.projet_essaie.interfaces.Perissable;
import java.time.Duration;
import java.time.LocalDateTime;

public abstract class Produit implements Perissable {
    private String nom;
    private double quantite;              // en kg
    private LocalDateTime dateLimite;
    private boolean declasse;

    public Produit(String nom, double quantite, LocalDateTime dateLimite) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du produit est obligatoire");
        }
        this.nom = nom.trim();
        setQuantite(quantite);
        this.dateLimite = dateLimite;
        this.declasse = false;
    }

    public String getNom() { return nom; }
    public double getQuantite() { return quantite; }
    public LocalDateTime getDateLimite() { return dateLimite; }

    public void setQuantite(double quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive");
        }
        this.quantite = quantite;
    }

    // Minutes avant la date limite (négatif si dépassée)
    protected long minutesAvantLimite() {
        return Duration.between(LocalDateTime.now(), dateLimite).toMinutes();
    }

    // Chaque type de produit calcule son temps restant à sa façon (polymorphisme)
    @Override
    public abstract long getTempsRestant();

    public abstract String getType();

    @Override
    public boolean estConsommable() {
        return !declasse && getTempsRestant() > 0;
    }

    @Override
    public void declasser() {
        this.declasse = true;
    }

    @Override
    public String toString() {
        return nom + " (" + quantite + " kg)";
    }
}

