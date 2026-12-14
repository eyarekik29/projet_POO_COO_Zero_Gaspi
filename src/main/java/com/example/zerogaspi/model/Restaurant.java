package com.example.zerogaspi.model;

public class Restaurant extends Donateur {
    private String specialite;

    public Restaurant(String nom, String motDePasse, String adresse, String specialite) {
        super(nom, motDePasse, adresse);
        this.specialite = specialite;
    }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
}
