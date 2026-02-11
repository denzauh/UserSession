package zad;

public class User {
    private String login;
    private String haslo;
    private String rola;

    public User(String login, String haslo, String rola) {
        this.login = login;
        this.haslo = haslo;
        this.rola = rola;
    }

    public String getLogin() { return login; }
    public String getHaslo() { return haslo; }
    public String getRola() { return rola; }
}
