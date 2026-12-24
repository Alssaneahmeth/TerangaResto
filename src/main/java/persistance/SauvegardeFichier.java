package persistance;

import modele.Article;
import modele.Boisson;
import modele.Commande;
import modele.Plat;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SauvegardeFichier {

    public static final String FICHIER = "commandes.txt";

    private static final DateTimeFormatter FORMAT_DATE =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

public void enregistrerCommande(Commande c) {
    StringBuilder detail = new StringBuilder();
    for (Article a : c.getArticles()) {
        if (detail.length() > 0) detail.append(", ");
        detail.append(a.getNom());
    }

    String ligne = LocalDateTime.now().format(FORMAT_DATE)
            + " | Table " + c.getNumeroTable()
            + " | " + c.getArticles().size() + " articles"
            + " | Total : " + String.format(Locale.US, "%.2f", c.calculerPrix()) + " FCFA"
            + " | " + detail;

    try (PrintWriter pw = new PrintWriter(new FileWriter(FICHIER, true))) {
        pw.println(ligne);
    } catch (IOException e) {
        System.err.println("Erreur d'écriture dans " + FICHIER + " : " + e.getMessage());
    }
}

    public List<String> lireHistorique() {
        Path chemin = Paths.get(FICHIER);
        if (!Files.exists(chemin)) {
            return new ArrayList<>();
        }
        try {
            return Files.readAllLines(chemin);
        } catch (IOException e) {
            System.err.println("Erreur de lecture de " + FICHIER + " : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public List<Article> chargerMenuParDefaut() {
        List<Article> menu = new ArrayList<>();

        // Plat(nom, prix, categorie)
        menu.add(new Plat("Thiéboudienne", 3500, "Plat principal"));
        menu.add(new Plat("Yassa poulet", 3000, "Plat principal"));
        menu.add(new Plat("Mafé boeuf", 3000, "Plat principal"));
        menu.add(new Plat("Dibi agneau", 4000, "Plat principal"));
        menu.add(new Plat("Salade composée", 2000, "Entrée"));
        menu.add(new Plat("Riz aux légumes", 2500, "Végétarien"));

        // Boisson(nom, prix, estFraiche)
        menu.add(new Boisson("Eau minérale", 500, true));
        menu.add(new Boisson("Jus de bissap", 700, true));
        menu.add(new Boisson("Jus de gingembre", 700, true));
        menu.add(new Boisson("Café Touba", 500, false));

        return menu;
    }
}