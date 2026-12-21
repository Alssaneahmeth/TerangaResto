package vue;

import controleur.GestionRestaurant;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestTicket extends Application {
    @Override
    public void start(Stage stage) {
        GestionRestaurant g = new GestionRestaurant();
        g.demarrerCommande(1);
        g.ajouterAuPanier(g.getCarteMenu().get(0));
        g.ajouterAuPanier(g.getCarteMenu().get(3));

        PanneauTicket p = new PanneauTicket(g);
        p.rafraichir();
        stage.setScene(new Scene(p, 350, 450));
        stage.setTitle("Test ticket");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}