package com.example.zerogaspi.model;

import com.example.projet_essaie.interfaces.Valorisable;

public abstract class Valorisation implements Valorisable {
    private Produit produit;

    public Valorisation(Produit produit) {
        this.produit = produit;
    }

    public Produit getProduit() { return produit; }

    @Override
    public abstract double calculerRendement();

    @Override
    public abstract String getFiliere();

    @Override
    public abstract String getUnite();
}


