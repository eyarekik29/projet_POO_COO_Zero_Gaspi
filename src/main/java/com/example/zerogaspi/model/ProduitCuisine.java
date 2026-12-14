package com.example.zerogaspi.model;

import java.time.LocalDateTime;

public class ProduitCuisine extends Produit {

    public ProduitCuisine(String nom, double quantite, LocalDateTime dateLimite) {
        super(nom, quantite, dateLimite);
    }

    // Un plat cuisiné est retiré 10 minutes avant sa limite (marge de sécurité)
    @Override
    public long getTempsRestant() {
        return minutesAvantLimite() - 10;
    }

    @Override
    public String getType() { return "Cuisiné"; }
}

