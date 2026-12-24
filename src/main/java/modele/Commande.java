package modele;

import java.util.ArrayList;
import java.util.List;

public class Commande implements Facturable {
    private int numeroTable;
    private String statut; // "EN_COURS" ou "PAYEE"
    private List<Article> articles;
    private String etatCuisine = "EN_ATTENTE"; // EN_ATTENTE, EN_PREPARATION, PRETE

    public Commande(int numeroTable) {
        this.numeroTable = numeroTable;
        this.statut = "EN_COURS";
        this.articles = new ArrayList<>();
    }

    public void ajouterArticle(Article article) {
        if (article != null) {
            this.articles.add(article);
        }
    }

    public void retirerArticle(int index) {
        if (index >= 0 && index < articles.size()) {
            this.articles.remove(index);
        }
    }

    public void validerPaiement() {
        this.statut = "PAYEE";
    }

    @Override
    public double calculerPrix() {
        double total = 0;
        for (Article a : articles) {
            total += a.calculerPrix(); // Polymorphisme !
        }
        return total;
    }

    @Override
    public String genererLigneTicket() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== TICKET TABLE ").append(numeroTable).append(" ===\n");
        for (Article a : articles) {
            sb.append(" - ").append(a.genererLigneTicket()).append("\n");
        }
        sb.append("TOTAL À PAYER : ").append(calculerPrix()).append(" FCFA\n");
        sb.append("Statut : ").append(statut);
        return sb.toString();
    }

    
    public int getNumeroTable() { return numeroTable; }
    public String getStatut() { return statut; }
    public List<Article> getArticles() { return articles; }
    //Methodes pour mettre les commandes en attente 
    public String getEtatCuisine() { return etatCuisine; }
    public void setEtatCuisine(String etat) { this.etatCuisine = etat; }
}
