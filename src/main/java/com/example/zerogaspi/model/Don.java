package com.example.zerogaspi.model;

public class Don {
    private static int compteur = 1;

    private int id;
    private Produit produit;
    private Donateur donateur;
    private Beneficiaire beneficiaire;
    private StatutDon statut;

    public Don(Produit produit, Donateur donateur) {
        this.id = compteur++;
        this.produit = produit;
        this.donateur = donateur;
        this.statut = StatutDon.PUBLIE;
    }

    public int getId() { return id; }
    public Produit getProduit() { return produit; }
    public Donateur getDonateur() { return donateur; }
    public Beneficiaire getBeneficiaire() { return beneficiaire; }
    public StatutDon getStatut() { return statut; }

    public void reserver(Beneficiaire b) {
        if (statut != StatutDon.PUBLIE) {
            throw new IllegalStateException("Ce don n'est plus disponible");
        }
        if (!produit.estConsommable()) {
            throw new IllegalStateException("Ce produit n'est plus consommable");
        }
        this.beneficiaire = b;
        this.statut = StatutDon.RESERVE;
    }

    public void livrer() {
        if (statut != StatutDon.RESERVE) {
            throw new IllegalStateException("Le don doit être réservé avant d'être livré");
        }
        this.statut = StatutDon.LIVRE;
    }

    // Retourne true si le don vient d'expirer
    public boolean verifierExpiration() {
        if (statut == StatutDon.PUBLIE && !produit.estConsommable()) {
            produit.declasser();
            statut = StatutDon.EXPIRE;
            return true;
        }
        return false;
    }
}
