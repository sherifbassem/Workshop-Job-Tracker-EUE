public class LoginManager {

    private static final int MAX_LOGIN_ATTEMPTS = 3;

    private static String[] usernames = {"owner", "mechanic"};
    private static String[] passwords = {"owner123", "mech123"};
    private static String[] roles = {"owner", "mechanic"};

    public static String login() {
        for (int attempt = 1; attempt <= MAX_LOGIN_ATTEMPTS; attempt++) {
            String username = InputHelper.readLine("Username: ").trim();
            String password = InputHelper.readLine("Password: ");

            for (int i = 0; i < usernames.length; i++) {
                if (username.equals(usernames[i]) && password.equals(passwords[i])) {
                    System.out.println("Login successful. Welcome, " + roles[i] + ".");
                    return roles[i];
                }
            }

            System.out.println("Invalid username or password.");
        }
        return null;
    }
}
