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

            // Amélioration de l'interface : scène + feuille de style
            Scene scene = new Scene(racine, 1000, 650);
            scene.getStylesheets().add(Main.class.getResource("/style.css").toExternalForm());

            stage.setTitle("Gestion des Commandes d'un Restaurant");
            stage.setScene(scene);
            stage.show();
        }
    }

    public static void main(String[] args) {
        Application.launch(App.class, args);
    }
}