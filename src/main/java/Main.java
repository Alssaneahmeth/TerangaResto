import controleur.AuthController;
import controleur.GestionRestaurant;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import modele.Utilisateur;
import vue.FenetrePrincipale;
import vue.LoginView;
import vue.VueCaissier;
import vue.VueCuisinier;

public class Main {

    public static class App extends Application {

        // Un seul gestionnaire partagé entre le serveur et le cuisinier
        private final GestionRestaurant gestion = new GestionRestaurant();

        @Override
        public void start(Stage stage) {
            AuthController auth = new AuthController();

            LoginView login = new LoginView(auth, utilisateur -> {
                // La fenêtre de connexion reste ouverte : on peut se connecter à nouveau
                ouvrirFenetrePrincipale(utilisateur);
            });

            stage.setTitle("TerangaResto - Connexion");
            stage.setScene(login.creerScene());
            stage.show();
        }

        private void ouvrirFenetrePrincipale(Utilisateur utilisateur) {
            Stage fenetre = new Stage();
            Scene scene;

            switch (utilisateur.getRole()) {
                case "SERVEUR" -> {
                    FenetrePrincipale racine = new FenetrePrincipale(gestion);
                    scene = new Scene(racine, 1000, 650);
                    scene.getStylesheets().add(Main.class.getResource("/style.css").toExternalForm());
                    fenetre.setTitle("TerangaResto - Salle (" + utilisateur.getLogin() + ")");
                }
                case "CUISINIER" -> {
                    scene = new Scene(new VueCuisinier(gestion), 1000, 650);
                    fenetre.setTitle("TerangaResto - Cuisine (" + utilisateur.getLogin() + ")");
                }
               case "CAISSIER" -> {
               scene = new Scene(new VueCaissier(gestion), 1000, 650);
               fenetre.setTitle("TerangaResto - Caisse (" + utilisateur.getLogin() + ")");
               }
                default -> throw new IllegalStateException("Rôle inconnu : " + utilisateur.getRole());
            }

            fenetre.setScene(scene);
            fenetre.show();
        }
    }

    public static void main(String[] args) {
        Application.launch(App.class, args);
    }
}