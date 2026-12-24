import controleur.AuthController;
import controleur.GestionRestaurant;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import modele.Utilisateur;
import vue.FenetrePrincipale;
import vue.LoginView;

public class Main {

    public static class App extends Application {

        @Override
        public void start(Stage stage) {
            AuthController auth = new AuthController();
            LoginView login = new LoginView(auth, utilisateur -> {
                stage.close();
                ouvrirFenetrePrincipale(utilisateur);
            });

            stage.setTitle("TerangaResto - Connexion");
            stage.setScene(login.creerScene());
            stage.show();
        }

private void ouvrirFenetrePrincipale(Utilisateur utilisateur) {
    Stage stage = new Stage();
    Scene scene;

    switch (utilisateur.getRole()) {
        case "SERVEUR" -> {
            FenetrePrincipale racine = new FenetrePrincipale(new GestionRestaurant());
            scene = new Scene(racine, 1000, 650);
            scene.getStylesheets().add(Main.class.getResource("/style.css").toExternalForm());
            stage.setTitle("TerangaResto - Salle (" + utilisateur.getLogin() + ")");
        }
        case "CUISINIER" -> {
            scene = new Scene(new Label("Vue cuisinier : à compléter"), 1000, 650);
            stage.setTitle("TerangaResto - Cuisine (" + utilisateur.getLogin() + ")");
        }
        case "CAISSIER" -> {
            scene = new Scene(new Label("Vue caissier : à compléter"), 1000, 650);
            stage.setTitle("TerangaResto - Caisse (" + utilisateur.getLogin() + ")");
        }
        default -> throw new IllegalStateException("Rôle inconnu : " + utilisateur.getRole());
    }

    stage.setScene(scene);
    stage.show();
}
    }


    public static void main(String[] args) {
    // System.out.println(controleur.Securite.hacher("CAISSIER1234"));
    Application.launch(App.class, args);
}
}