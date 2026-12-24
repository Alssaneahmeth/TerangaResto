package vue;

import controleur.GestionRestaurant;
import modele.Article;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/** Fenêtre principale : catalogue à gauche, ticket à droite. */
public class FenetrePrincipale extends HBox {

    private final GestionRestaurant controleur;
    private final PanneauTicket ticket;
    private final ComboBox<Integer> choixTable = new ComboBox<>();

    public FenetrePrincipale(GestionRestaurant controleur) {
        this.controleur = controleur;
        this.ticket = new PanneauTicket(controleur, false);
        setSpacing(10);
        setPadding(new Insets(10));

        choixTable.getItems().addAll(1, 2, 3, 4, 5, 6);
        choixTable.setValue(1);
        choixTable.setOnAction(e -> changerTable());

        // Un bouton par article du menu, sur 2 colonnes
        GridPane boutons = new GridPane();
        boutons.setHgap(8);
        boutons.setVgap(8);
        int i = 0;
        for (Article article : controleur.getCarteMenu()) {
            String texte = article.genererLigneTicket().replaceFirst("^\\s*-\\s*", "").trim();
            Button bouton = new Button(texte);
            bouton.setPrefSize(220, 60);
            bouton.setWrapText(true);
            bouton.setOnAction(e -> ajouter(article));
            boutons.add(bouton, i % 2, i / 2);
            i++;
        }

        // Envoi de la commande en cuisine (BF4)
        Button envoyer = new Button("Envoyer en cuisine");
        envoyer.setPrefWidth(220);
        envoyer.setOnAction(e -> {
            controleur.envoyerEnCuisine();
            ticket.rafraichir();
        });

        VBox catalogue = new VBox(10, new HBox(8, new Label("Table :"), choixTable), boutons, envoyer);
        HBox.setHgrow(ticket, Priority.ALWAYS);
        getChildren().addAll(catalogue, ticket);

        changerTable();
    }

    private void changerTable() {
        controleur.demarrerCommande(choixTable.getValue());
        ticket.rafraichir();
    }

    private void ajouter(Article article) {
        // Après un encaissement, il n'y a plus de commande : on en ouvre une
        if (controleur.getCommandeActuelle() == null) {
            controleur.demarrerCommande(choixTable.getValue());
        }
        controleur.ajouterAuPanier(article);
        ticket.rafraichir();
    }
}