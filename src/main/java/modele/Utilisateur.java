package modele;

public class Utilisateur {
    private final String login;
    private final String motDePasseHache;
    private final String role; // SERVEUR, CUISINIER ou CAISSIER

    public Utilisateur(String login, String motDePasseHache, String role) {
        this.login = login;
        this.motDePasseHache = motDePasseHache;
        this.role = role;
    }

    public String getLogin() { return login; }
    public String getMotDePasseHache() { return motDePasseHache; }
    public String getRole() { return role; }
}