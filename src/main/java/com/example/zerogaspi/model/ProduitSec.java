package com.example.zerogaspi.model;

import java.time.LocalDateTime;

public class ProduitSec extends Produit {

    public ProduitSec(String nom, double quantite, LocalDateTime dateLimite) {
        super(nom, quantite, dateLimite);
    }

    // Un produit sec reste consommable 1 jour après la date indiquée
    @Override
    public long getTempsRestant() {
        return minutesAvantLimite() + 24 * 60;
    }

    @Override
    public String getType() { return "Sec"; }
}


