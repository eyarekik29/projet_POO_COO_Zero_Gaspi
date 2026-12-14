package com.example.zerogaspi.model;

public class Administrateur extends Utilisateur {

    public Administrateur(String nom, String motDePasse) {
        super(nom, motDePasse);
    }

    @Override
    public String getRole() { return "Administrateur"; }
}
