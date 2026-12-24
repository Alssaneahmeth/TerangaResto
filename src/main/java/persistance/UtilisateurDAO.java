package persistance;

import modele.Utilisateur;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

public class UtilisateurDAO {

    private static final Path FICHIER = Path.of("utilisateurs.txt");

    public Optional<Utilisateur> trouverParLogin(String login) throws IOException {
        if (!Files.exists(FICHIER)) {
            return Optional.empty();
        }
        for (String ligne : Files.readAllLines(FICHIER, StandardCharsets.UTF_8)) {
            String[] champs = ligne.split(";");
            if (champs.length == 3 && champs[0].equals(login)) {
                return Optional.of(new Utilisateur(champs[0], champs[1], champs[2]));
            }
        }
        return Optional.empty();
    }
}