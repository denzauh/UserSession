package zad;

public class Session {
    private static User loggedUser;

    public static void login(User user) { loggedUser = user; }
    public static void logout() { loggedUser = null; }
    public static User getUser() { return loggedUser; }
}
