package com.example.zerogaspi.model;

public abstract class Utilisateur {
    private String nom;
    private String motDePasse;

    public Utilisateur(String nom, String motDePasse) {
        setNom(nom);
        setMotDePasse(motDePasse);
    }

    public String getNom() { return nom; }

    public void setNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        this.nom = nom.trim();
    }

    public void setMotDePasse(String motDePasse) {
        if (motDePasse == null || motDePasse.length() < 3) {
            throw new IllegalArgumentException("Le mot de passe doit contenir au moins 3 caractères");
        }
        this.motDePasse = motDePasse;
    }

    public boolean verifierMotDePasse(String mdp) {
        return motDePasse.equals(mdp);
    }

    // Redéfini dans chaque sous-classe (polymorphisme)
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " : " + nom;
    }
}

