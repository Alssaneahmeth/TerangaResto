package vue;

import controleur.GestionRestaurant;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import modele.Article;
import modele.Commande;

public class VueCuisinier extends BorderPane {

    private final GestionRestaurant gestion;
    private final VBox listeCommandes = new VBox(12);

    public VueCuisinier(GestionRestaurant gestion) {
        this.gestion = gestion;
        setPadding(new Insets(15));

        Label titre = new Label("Cuisine : commandes en attente");
        titre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        setTop(titre);
        setMargin(titre, new Insets(0, 0, 10, 0));

        listeCommandes.setPadding(new Insets(5));
        setCenter(new ScrollPane(listeCommandes));

        // Rafraîchissement automatique toutes les 2 secondes
        Timeline rafraichissement = new Timeline(new KeyFrame(Duration.seconds(2), e -> actualiser()));
        rafraichissement.setCycleCount(Timeline.INDEFINITE);
        rafraichissement.play();

        actualiser();
    }

    public void actualiser() {
        listeCommandes.getChildren().clear();
        for (Commande c : gestion.getCommandesEnCuisine()) {
            if (!"PRETE".equals(c.getEtatCuisine())) {
                listeCommandes.getChildren().add(creerCarte(c));
            }
        }
    }

    private VBox creerCarte(Commande c) {
        String libelle = "EN_PREPARATION".equals(c.getEtatCuisine()) ? "En préparation" : "En attente";
        Label entete = new Label("Table " + c.getNumeroTable() + " : " + libelle);
        entete.setStyle("-fx-font-weight: bold; -fx-font-size: 15px;");

        VBox carte = new VBox(6, entete);
        for (Article a : c.getArticles()) {
            carte.getChildren().add(new Label("• " + a.genererLigneTicket()));
        }

        Button bouton;
        if ("EN_ATTENTE".equals(c.getEtatCuisine())) {
            bouton = new Button("Commencer la préparation");
            bouton.setOnAction(e -> {
                c.setEtatCuisine("EN_PREPARATION");
                actualiser();
            });
        } else {
            bouton = new Button("Commande prête");
            bouton.setOnAction(e -> {
                c.setEtatCuisine("PRETE");
                actualiser();
            });
        }
        carte.getChildren().add(bouton);

        carte.setStyle("-fx-border-color: #888; -fx-border-radius: 6; -fx-background-radius: 6;"
                + " -fx-padding: 10; -fx-background-color: white;");
        return carte;
    }
}