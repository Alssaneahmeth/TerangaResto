package controleur;

import modele.*;
import java.util.ArrayList;
import java.util.List;

public class GestionRestaurant {
    private List<Article> carteMenu;
    private Commande commandeActuelle;

    public GestionRestaurant() {
        this.carteMenu = new ArrayList<>();
        initialiserMenuParDefaut();
    }

    private void initialiserMenuParDefaut() {
        carteMenu.add(new Plat("Thiéboudienne", 2500, "Plat principal"));
        carteMenu.add(new Plat("Yassa Poulet", 2000, "Plat principal"));
        carteMenu.add(new Plat("Salade Composée", 1500, "Entrée"));
        carteMenu.add(new Boisson("Jus de Bissap", 500, true));
        carteMenu.add(new Boisson("Eau Minérale", 500, true));
        carteMenu.add(new Boisson("Café Touba", 300, false));
    }

    public void demarrerCommande(int numeroTable) {
        this.commandeActuelle = new Commande(numeroTable);
    }

    public void ajouterAuPanier(Article article) {
        if (commandeActuelle != null) {
            commandeActuelle.ajouterArticle(article);
        }
    }

    public Commande encaisserCommandeActuelle() {
        if (commandeActuelle == null || commandeActuelle.getArticles().isEmpty()) {
            return null; // Empêche d'encaisser une commande vide
        }
        commandeActuelle.validerPaiement();
        Commande commandePayee = this.commandeActuelle;
        this.commandeActuelle = null; // Remet à zéro pour le client suivant
        return commandePayee;
    }

    public List<Article> getCarteMenu() {
        return carteMenu;
    }

    public Commande getCommandeActuelle() {
        return commandeActuelle;
    }
}
