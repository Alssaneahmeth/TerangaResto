import controleur.GestionRestaurant;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import vue.FenetrePrincipale;

public class Main {

    public static class App extends Application {
        @Override
        public void start(Stage stage) {
            FenetrePrincipale racine = new FenetrePrincipale(new GestionRestaurant());
            stage.setTitle("Gestion des Commandes d'un Restaurant");
            stage.setScene(new Scene(racine, 900, 600));
            stage.show();
        }
    }

    public static void main(String[] args) {
        Application.launch(App.class, args);
    }
}