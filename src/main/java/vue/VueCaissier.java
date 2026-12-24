package vue;

import controleur.GestionRestaurant;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import modele.Article;
import modele.Commande;

import java.util.List;

/** Vue du caissier : commandes envoyées par le serveur, détail et encaissement (BF10 à BF13). */
public class VueCaissier extends BorderPane {

    private final GestionRestaurant gestion;
    private final ListView<Commande> listeCommandes = new ListView<>();
    private final ListView<String> detail = new ListView<>();
    private final Label lblTotal = new Label("Total à payer : 0 FCFA");

    public VueCaissier(GestionRestaurant gestion) {
        this.gestion = gestion;
        setPadding(new Insets(15));

        // Affichage d'une commande dans la liste de gauche
        listeCommandes.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Commande c, boolean vide) {
                super.updateItem(c, vide);
                setText(vide || c == null ? null
                        : "Table " + c.getNumeroTable() + " - " + libelle(c)
                          + " - " + String.format("%.0f", c.calculerPrix()) + " FCFA");
            }
        });
        listeCommandes.getSelectionModel().selectedItemProperty()
                .addListener((obs, ancien, nouveau) -> afficherDetail(nouveau));
        listeCommandes.setPrefWidth(320);

        // Boutons à droite
        Button btnEncaisser = new Button("Encaisser la commande");
        Button btnHistorique = new Button("Voir l'historique");
        btnEncaisser.setMaxWidth(Double.MAX_VALUE);
        btnHistorique.setMaxWidth(Double.MAX_VALUE);
        btnEncaisser.setOnAction(e -> encaisser());
        btnHistorique.setOnAction(e -> ouvrirHistorique());

        VBox droite = new VBox(10, detail, lblTotal, btnEncaisser, btnHistorique);
        VBox.setVgrow(detail, javafx.scene.layout.Priority.ALWAYS);

        Label titre = new Label("Caisse : commandes à encaisser");
        titre.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        setTop(titre);
        setMargin(titre, new Insets(0, 0, 10, 0));

        setLeft(listeCommandes);
        setMargin(listeCommandes, new Insets(0, 10, 0, 0));
        setCenter(droite);

        // Rafraîchissement automatique toutes les 2 secondes
        Timeline rafraichissement = new Timeline(new KeyFrame(Duration.seconds(2), e -> actualiser()));
        rafraichissement.setCycleCount(Timeline.INDEFINITE);
        rafraichissement.play();

        actualiser();
    }

    /** Recharge la liste en gardant la commande sélectionnée. */
    public void actualiser() {
        Commande selection = listeCommandes.getSelectionModel().getSelectedItem();
        listeCommandes.getItems().setAll(gestion.getCommandesEnCuisine());
        if (selection != null && listeCommandes.getItems().contains(selection)) {
            listeCommandes.getSelectionModel().select(selection);
        } else {
            afficherDetail(null);
        }
    }

    private void afficherDetail(Commande c) {
        detail.getItems().clear();
        if (c == null) {
            lblTotal.setText("Total à payer : 0 FCFA");
            return;
        }
        for (Article a : c.getArticles()) {
            detail.getItems().add(a.genererLigneTicket());
        }
        lblTotal.setText("Total à payer : " + String.format("%.0f", c.calculerPrix()) + " FCFA");
    }

    private void encaisser() {
        Commande c = listeCommandes.getSelectionModel().getSelectedItem();
        if (c == null) {
            new Alert(Alert.AlertType.WARNING, "Sélectionnez une commande à encaisser.").showAndWait();
            return;
        }
        gestion.encaisserCommande(c);
        new Alert(Alert.AlertType.INFORMATION,
                "Table " + c.getNumeroTable() + " encaissée : "
                + String.format("%.0f", c.calculerPrix()) + " FCFA").showAndWait();
        actualiser();
    }

    private void ouvrirHistorique() {
        List<String> lignes = gestion.getHistorique();
        ListView<String> vue = new ListView<>();
        if (lignes.isEmpty()) {
            vue.getItems().add("Aucune commande encaissée pour le moment.");
        } else {
            vue.getItems().addAll(lignes);
        }
        Stage fenetre = new Stage();
        fenetre.setTitle("Historique des commandes");
        fenetre.setScene(new Scene(vue, 550, 400));
        fenetre.show();
    }

    private String libelle(Commande c) {
        return switch (c.getEtatCuisine()) {
            case "EN_PREPARATION" -> "En préparation";
            case "PRETE" -> "Prête";
            default -> "En attente";
        };
    }
}