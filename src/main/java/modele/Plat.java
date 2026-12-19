package modele;

public class Plat extends Article {
    private String categorie;

    public Plat(String nom, double prix, String categorie) {
        super(nom, prix); // Appelle le constructeur de Article
        this.categorie = categorie;
    }

    public String getCategorie() {
        return categorie;
    }
}