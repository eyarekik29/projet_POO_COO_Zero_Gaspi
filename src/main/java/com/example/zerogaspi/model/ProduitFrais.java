package com.example.zerogaspi.model;

import java.time.LocalDateTime;

public class ProduitFrais extends Produit {

    public ProduitFrais(String nom, double quantite, LocalDateTime dateLimite) {
        super(nom, quantite, dateLimite);
    }

    @Override
    public long getTempsRestant() {
        return minutesAvantLimite();
    }

    @Override
    public String getType() { return "Frais"; }
}

