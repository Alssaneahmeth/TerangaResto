package controleur;

import modele.*;
import java.util.ArrayList;
import java.util.List;
import persistance.SauvegardeFichier; 

public class GestionRestaurant {
    private List<Article> carteMenu;
    private Commande commandeActuelle;
    private final SauvegardeFichier sauvegarde = new SauvegardeFichier();
//Pour separer les tache 
    private final List<Commande> commandesEnCuisine = new ArrayList<>();
    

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
        sauvegarde.enregistrerCommande(commandePayee);   // <-- LA LIGNE AJOUTÉE
        commandesEnCuisine.remove(commandePayee); //pour retirer la commande payée de la liste,
        this.commandeActuelle = null; // Remet à zéro pour le client suivant
        return commandePayee;
    }

    public List<Article> getCarteMenu() {
        return carteMenu;
    }

    public Commande getCommandeActuelle() {
        return commandeActuelle;
    }
    // nouvelle méthode :
     public List<String> getHistorique() {
        return sauvegarde.lireHistorique();
    }

    public void envoyerEnCuisine() {
       if (commandeActuelle != null
            && !commandeActuelle.getArticles().isEmpty()
            && !commandesEnCuisine.contains(commandeActuelle)) {
        commandesEnCuisine.add(commandeActuelle);
        // Une nouvelle commande vide pour la table : le ticket se vide
        commandeActuelle = new Commande(commandeActuelle.getNumeroTable());
       }
    }
    public Commande encaisserCommande(Commande c) {
    if (c == null || !commandesEnCuisine.contains(c)) {
        return null;
    }
    c.validerPaiement();
    sauvegarde.enregistrerCommande(c);
    commandesEnCuisine.remove(c);
    return c;
   }

public List<Commande> getCommandesEnCuisine() {
    return commandesEnCuisine;
   }
}
