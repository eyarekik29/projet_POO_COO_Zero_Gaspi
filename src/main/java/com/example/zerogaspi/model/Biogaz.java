package com.example.zerogaspi.model;

public class Biogaz extends Valorisation {

    public Biogaz(Produit produit) {
        super(produit);
    }

    // 1 kg de déchet donne environ 1,5 kWh d'énergie
    @Override
    public double calculerRendement() {
        return getProduit().getQuantite() * 1.5;
    }

    @Override
    public String getFiliere() { return "Biogaz"; }

    @Override
    public String getUnite() { return "kWh"; }
}
