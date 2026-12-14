package com.example.zerogaspi.model;

public class Compostage extends Valorisation {

    public Compostage(Produit produit) {
        super(produit);
    }

    // 1 kg de déchet donne environ 0,4 kg de compost
    @Override
    public double calculerRendement() {
        return getProduit().getQuantite() * 0.4;
    }

    @Override
    public String getFiliere() { return "Compostage"; }

    @Override
    public String getUnite() { return "kg de compost"; }
}

