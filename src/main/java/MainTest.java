import controleur.GestionRestaurant;
import modele.Article;
import modele.Commande;

public class MainTest {
    public static void main(String[] args) {
        GestionRestaurant resto = new GestionRestaurant();

        // 1. On ouvre une commande sur la Table 3
        resto.demarrerCommande(3);

        // 2. On ajoute le 1er plat (Thiéboudienne) et la 1ère boisson (Bissap)
        Article plat1 = resto.getCarteMenu().get(0);
        Article boisson1 = resto.getCarteMenu().get(3);

        resto.ajouterAuPanier(plat1);
        resto.ajouterAuPanier(boisson1);

        // 3. On encaisse et on affiche le ticket
        Commande payee = resto.encaisserCommandeActuelle();
        if (payee != null) {
            System.out.println(payee.genererLigneTicket());
        }
    }
} 
