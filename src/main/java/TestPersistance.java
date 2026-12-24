import modele.Article;
import modele.Commande;
import persistance.SauvegardeFichier;

import java.util.List;

public class TestPersistance {
    public static void main(String[] args) {
        SauvegardeFichier sf = new SauvegardeFichier();

        System.out.println("Historique avant : " + sf.lireHistorique().size() + " ligne(s)");

        List<Article> menu = sf.chargerMenuParDefaut();
        System.out.println("Carte : " + menu.size() + " articles");

        Commande c = new Commande(2);
        c.ajouterArticle(menu.get(0));
        c.ajouterArticle(menu.get(4));
        c.ajouterArticle(menu.get(6));
        sf.enregistrerCommande(c);

        for (String ligne : sf.lireHistorique()) {
            System.out.println(ligne);
        }
    }
}