package controleur;

import modele.Utilisateur;
import persistance.UtilisateurDAO;

import java.io.IOException;
import java.util.Optional;

public class AuthController {

    private final UtilisateurDAO dao = new UtilisateurDAO();

    public Optional<Utilisateur> authentifier(String login, String motDePasse) throws IOException {
        String hash = Securite.hacher(motDePasse);
        return dao.trouverParLogin(login)
                  .filter(u -> u.getMotDePasseHache().equals(hash));
    }
}