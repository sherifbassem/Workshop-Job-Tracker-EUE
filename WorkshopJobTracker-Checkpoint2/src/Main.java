public class Main {

    public static void main(String[] args) {
        System.out.println("=== Workshop Job Tracker ===");

        String role = LoginManager.login();

        if (role == null) {
            System.out.println("Too many wrong attempts. The program is locked.");
        } else {
            Menu.run(role);
        }

        System.out.println("Goodbye.");
    }
}
