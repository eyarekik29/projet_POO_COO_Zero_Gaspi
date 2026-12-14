package com.example.zerogaspi.model;

public class Donateur extends Utilisateur {
    private String adresse;

    public Donateur(String nom, String motDePasse, String adresse) {
        super(nom, motDePasse);
        this.adresse = adresse;
    }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    @Override
    public String getRole() { return "Donateur"; }
}

