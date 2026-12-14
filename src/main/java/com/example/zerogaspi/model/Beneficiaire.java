package com.example.zerogaspi.model;

public class Beneficiaire extends Utilisateur {
    private int nbPersonnes;

    public Beneficiaire(String nom, String motDePasse, int nbPersonnes) {
        super(nom, motDePasse);
        setNbPersonnes(nbPersonnes);
    }

    public int getNbPersonnes() { return nbPersonnes; }

    public void setNbPersonnes(int nbPersonnes) {
        if (nbPersonnes <= 0) {
            throw new IllegalArgumentException("Le nombre de personnes doit être positif");
        }
        this.nbPersonnes = nbPersonnes;
    }

    @Override
    public String getRole() { return "Bénéficiaire"; }
}

