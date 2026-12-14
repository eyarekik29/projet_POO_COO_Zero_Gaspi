package com.example.zerogaspi.service;

import com.example.zerogaspi.model.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Gestionnaire {

    // Une seule instance partagée par toute l'application
    private static final Gestionnaire INSTANCE = new Gestionnaire();
    public static Gestionnaire getInstance() { return INSTANCE; }

    private List<Utilisateur> utilisateurs = new ArrayList<>();
    private List<Don> dons = new ArrayList<>();
    private List<Valorisation> valorisations = new ArrayList<>();

    private Gestionnaire() {
        chargerDonneesDemo();
    }

    // ---------------- Utilisateurs ----------------

    public void inscrire(Utilisateur u) {
        for (Utilisateur existant : utilisateurs) {
            if (existant.getNom().equalsIgnoreCase(u.getNom())) {
                throw new IllegalArgumentException("Ce nom est déjà utilisé");
            }
        }
        utilisateurs.add(u);
    }

    // Retourne l'utilisateur connecté, ou null si les identifiants sont faux
    public Utilisateur connecter(String nom, String motDePasse) {
        for (Utilisateur u : utilisateurs) {
            if (u.getNom().equalsIgnoreCase(nom.trim()) && u.verifierMotDePasse(motDePasse)) {
                return u;
            }
        }
        return null;
    }

    // ---------------- Dons ----------------

    public Don publierDon(Donateur donateur, String type, String nomProduit,
                          double quantite, long dureeMinutes) {
        LocalDateTime limite = LocalDateTime.now().plusMinutes(dureeMinutes);
        Produit p;
        if (type.equals("Frais")) {
            p = new ProduitFrais(nomProduit, quantite, limite);
        } else if (type.equals("Cuisiné")) {
            p = new ProduitCuisine(nomProduit, quantite, limite);
        } else {
            p = new ProduitSec(nomProduit, quantite, limite);
        }
        Don don = new Don(p, donateur);
        dons.add(don);
        return don;
    }

    public List<Don> donsDisponibles() {
        List<Don> liste = new ArrayList<>();
        for (Don d : dons) {
            if (d.getStatut() == StatutDon.PUBLIE) {
                liste.add(d);
            }
        }
        return liste;
    }

    public List<Don> donsDuDonateur(Donateur donateur) {
        List<Don> liste = new ArrayList<>();
        for (Don d : dons) {
            if (d.getDonateur() == donateur) {
                liste.add(d);
            }
        }
        return liste;
    }

    public List<Don> donsDuBeneficiaire(Beneficiaire b) {
        List<Don> liste = new ArrayList<>();
        for (Don d : dons) {
            if (d.getBeneficiaire() == b) {
                liste.add(d);
            }
        }
        return liste;
    }

    public void reserver(Don don, Beneficiaire b) {
        don.reserver(b);
    }

    public void livrer(Don don) {
        don.livrer();
    }

    // ---------------- Péremption et valorisation ----------------

    // Vérifie tous les dons ; les produits périmés partent en valorisation.
    // Retourne le nombre de dons qui viennent d'expirer.
    public int verifierPeremptions() {
        int nb = 0;
        for (Don d : dons) {
            if (d.verifierExpiration()) {
                valoriser(d.getProduit());
                nb++;
            }
        }
        return nb;
    }

    private void valoriser(Produit p) {
        Valorisation v;
        if (p instanceof ProduitCuisine) {
            v = new Biogaz(p);        // plats cuisinés -> biogaz
        } else {
            v = new Compostage(p);    // le reste -> compost
        }
        valorisations.add(v);
    }

    public List<Valorisation> getValorisations() { return valorisations; }

    // ---------------- Bilan d'impact ----------------

    public double kgSauves() {
        double total = 0;
        for (Don d : dons) {
            if (d.getStatut() == StatutDon.LIVRE) {
                total += d.getProduit().getQuantite();
            }
        }
        return total;
    }

    public double kgEnCours() {
        double total = 0;
        for (Don d : dons) {
            if (d.getStatut() == StatutDon.PUBLIE || d.getStatut() == StatutDon.RESERVE) {
                total += d.getProduit().getQuantite();
            }
        }
        return total;
    }

    public double kgValorises() {
        double total = 0;
        for (Valorisation v : valorisations) {
            total += v.getProduit().getQuantite();
        }
        return total;
    }

    // Estimation : 1 kg de nourriture sauvée évite environ 2,5 kg de CO2
    public double co2Evite() {
        return kgSauves() * 2.5;
    }

    public int nombreDons() { return dons.size(); }

    // ---------------- Données de démonstration ----------------

    private void chargerDonneesDemo() {
        Restaurant resto = new Restaurant("Chez Salma", "1234", "Tunis", "Cuisine tunisienne");
        Donateur boulangerie = new Donateur("Boulangerie Amine", "1234", "Carthage");
        Beneficiaire asso = new Beneficiaire("Association Espoir", "1234", 40);
        Beneficiaire etudiant = new Beneficiaire("Etudiant Sami", "1234", 1);
        Administrateur admin = new Administrateur("admin", "admin");

        utilisateurs.add(resto);
        utilisateurs.add(boulangerie);
        utilisateurs.add(asso);
        utilisateurs.add(etudiant);
        utilisateurs.add(admin);

        LocalDateTime maintenant = LocalDateTime.now();
        dons.add(new Don(new ProduitFrais("Baguettes", 5, maintenant.plusHours(3)), boulangerie));
        dons.add(new Don(new ProduitCuisine("Couscous", 8, maintenant.plusHours(2)), resto));
        dons.add(new Don(new ProduitSec("Pâtes", 12, maintenant.plusDays(2)), resto));
        // Ce don est déjà périmé : il partira en valorisation à la vérification
        dons.add(new Don(new ProduitFrais("Yaourts", 3, maintenant.minusMinutes(30)), boulangerie));
    }
}

