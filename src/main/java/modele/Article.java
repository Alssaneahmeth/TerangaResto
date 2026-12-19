package modele;

public abstract class Article implements Facturable {
    protected String nom;
    protected double prix;

    public Article(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    public String getNom() {
        return nom;
    }

    @Override
    public double calculerPrix() {
        return this.prix;
    }

    @Override
    public String genererLigneTicket() {
        return nom + " - " + prix + " FCFA";
    }

    @Override
    public String toString() {
        return nom + " (" + prix + " FCFA)";
    }
}