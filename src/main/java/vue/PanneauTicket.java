package vue;

import controleur.GestionRestaurant;
import modele.Article;
import modele.Commande;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class PanneauTicket extends VBox {

    private final GestionRestaurant controleur;
    private final ListView<String> liste = new ListView<>();
    private final Label lblTotal = new Label("Total à payer : 0 FCFA");

    /**
     * @param modeCaissier true pour la caisse (encaissement et historique),
     *                     false pour le serveur (envoi en cuisine)
     */
    public PanneauTicket(GestionRestaurant controleur, boolean modeCaissier) {
        this.controleur = controleur;
        setSpacing(8);
        setPadding(new Insets(10));

        Button btnSupprimer = new Button("Supprimer la ligne");
        Button btnPrincipal = new Button(modeCaissier ? "Encaisser la commande" : "Envoyer en cuisine");
        Button btnHistorique = new Button("Voir l'historique");

        liste.getStyleClass().add("liste-ticket");
        lblTotal.getStyleClass().add("label-total");
        btnSupprimer.getStyleClass().add("bouton-supprimer");
        btnPrincipal.getStyleClass().add("bouton-encaisser");
        btnHistorique.getStyleClass().add("bouton-historique");

        btnSupprimer.setMaxWidth(Double.MAX_VALUE);
        btnPrincipal.setMaxWidth(Double.MAX_VALUE);
        btnHistorique.setMaxWidth(Double.MAX_VALUE);

        VBox.setVgrow(liste, Priority.ALWAYS);

        if (modeCaissier) {
            getChildren().addAll(liste, lblTotal, btnSupprimer, btnPrincipal, btnHistorique);
        } else {
            getChildren().addAll(liste, lblTotal, btnSupprimer, btnPrincipal);
        }

        // Supprimer une ligne (BF5)
        btnSupprimer.setOnAction(e -> {
            int i = liste.getSelectionModel().getSelectedIndex();
            Commande c = controleur.getCommandeActuelle();
            if (c != null && i >= 0) {
                c.retirerArticle(i);
                rafraichir();
            }
        });

        if (modeCaissier) {
            // Encaissement (BF11, BF12)
            btnPrincipal.setOnAction(e -> {
                Commande payee = controleur.encaisserCommandeActuelle();
                if (payee == null) {
                    new Alert(Alert.AlertType.WARNING,
                            "Commande vide ou aucune table sélectionnée !").showAndWait();
                    return;
                }
                new Alert(Alert.AlertType.INFORMATION,
                        "Commande encaissée : " + String.format("%.0f", payee.calculerPrix()) + " FCFA")
                        .showAndWait();
                rafraichir();
            });
            btnHistorique.setOnAction(e -> ouvrirHistorique());
        } else {
            // Envoi en cuisine (BF4)
            btnPrincipal.setOnAction(e -> {
                Commande c = controleur.getCommandeActuelle();
                if (c == null || c.getArticles().isEmpty()) {
                    new Alert(Alert.AlertType.WARNING,
                            "Ajoutez au moins un plat avant d'envoyer en cuisine.").showAndWait();
                    return;
                }
                controleur.envoyerEnCuisine();
                new Alert(Alert.AlertType.INFORMATION,
                        "Commande de la table " + c.getNumeroTable() + " envoyée en cuisine.").showAndWait();
            });
        }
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

    private void ouvrirHistorique() {
        List<String> lignes = controleur.getHistorique();
        ListView<String> vueHistorique = new ListView<>();
        if (lignes.isEmpty()) {
            vueHistorique.getItems().add("Aucune commande encaissée pour le moment.");
        } else {
            vueHistorique.getItems().addAll(lignes);
        }

        Scene scene = new Scene(vueHistorique, 550, 400);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        Stage fenetre = new Stage();
        fenetre.setTitle("Historique des commandes");
        fenetre.setScene(scene);
        fenetre.show();
    }
}