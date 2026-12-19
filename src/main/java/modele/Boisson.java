package modele;

public class Boisson extends Article {
    private boolean estFraiche;

    public Boisson(String nom, double prix, boolean estFraiche) {
        super(nom, prix);
        this.estFraiche = estFraiche;
    }

    public boolean isEstFraiche() {
        return estFraiche;
    }
}
