package vue;

import controleur.GestionRestaurant;
import modele.Article;
import modele.Commande;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class PanneauTicket extends VBox {
    private final GestionRestaurant controleur;
    private final ListView<String> liste = new ListView<>();
    private final Label lblTotal = new Label("Total à payer : 0 FCFA");

    public PanneauTicket(GestionRestaurant controleur) {
        this.controleur = controleur;
        setSpacing(8);
        setPadding(new Insets(10));

        lblTotal.setFont(Font.font("System", FontWeight.BOLD, 16));

        Button btnSupprimer = new Button("Supprimer la ligne");
        Button btnEncaisser = new Button("Encaisser la commande");
        Button btnHistorique = new Button("Voir l'historique");

        VBox.setVgrow(liste, Priority.ALWAYS);
        getChildren().addAll(liste, lblTotal, btnSupprimer, btnEncaisser, btnHistorique);

        btnSupprimer.setOnAction(e -> {
            int i = liste.getSelectionModel().getSelectedIndex();
            Commande c = controleur.getCommandeActuelle();
            if (c != null && i >= 0) {
                c.retirerArticle(i);
                rafraichir();
            }
        });

        btnEncaisser.setOnAction(e -> {
            Commande payee = controleur.encaisserCommandeActuelle();
            if (payee == null) {
                new Alert(Alert.AlertType.WARNING, "Commande vide ou aucune table sélectionnée !").showAndWait();
                return;
            }
            new Alert(Alert.AlertType.INFORMATION,
                    "Commande encaissée : " + String.format("%.0f", payee.calculerPrix()) + " FCFA").showAndWait();
            rafraichir();
        });

        btnHistorique.setOnAction(e ->
            new Alert(Alert.AlertType.INFORMATION, "Historique pas encore branché.").showAndWait());
    }

    // À appeler après chaque ajout d'article ou changement de table
    public void rafraichir() {
        liste.getItems().clear();
        Commande c = controleur.getCommandeActuelle();
        if (c == null) {
            lblTotal.setText("Total à payer : 0 FCFA");
            return;
        }
        for (Article a : c.getArticles()) {
            liste.getItems().add(a.genererLigneTicket());
        }
        lblTotal.setText("Total à payer : " + String.format("%.0f", c.calculerPrix()) + " FCFA");
    }
}