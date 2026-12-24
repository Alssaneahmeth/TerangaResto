package vue;

import controleur.AuthController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import modele.Utilisateur;

import java.util.function.Consumer;

public class LoginView {

    private final AuthController controleur;
    private final Consumer<Utilisateur> surConnexion;

    public LoginView(AuthController controleur, Consumer<Utilisateur> surConnexion) {
        this.controleur = controleur;
        this.surConnexion = surConnexion;
    }

    public Scene creerScene() {
        Label titre = new Label("TerangaResto - Connexion");
        titre.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField champLogin = new TextField();
        champLogin.setPromptText("Identifiant");

        PasswordField champMdp = new PasswordField();
        champMdp.setPromptText("Mot de passe");

        Label message = new Label();
        message.setStyle("-fx-text-fill: red;");

        Button boutonConnexion = new Button("Se connecter");
        boutonConnexion.setDefaultButton(true); // Entrée déclenche la connexion

        boutonConnexion.setOnAction(e -> {
            try {
                controleur.authentifier(champLogin.getText().trim(), champMdp.getText())
                          .ifPresentOrElse(
                              surConnexion,
                              () -> message.setText("Identifiant ou mot de passe incorrect.")
                          );
            } catch (Exception ex) {
                message.setText("Erreur de lecture des utilisateurs : " + ex.getMessage());
            }
            champMdp.clear();
        });

        VBox racine = new VBox(10, titre, champLogin, champMdp, boutonConnexion, message);
        racine.setAlignment(Pos.CENTER);
        racine.setPadding(new Insets(30));

        return new Scene(racine, 360, 300);
    }
}