import java.util.Scanner;

public class InputHelper {

    private static Scanner input = new Scanner(System.in);
    private static final int MAX_TEXT_LENGTH = 40;
    private static final int MAX_COST = 100000;

    public static String readLine(String message) {
        System.out.print(message);
        return input.nextLine();
    }

    public static int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            if (input.hasNextInt()) {
                int number = input.nextInt();
                input.nextLine();
                if (number >= min && number <= max) {
                    return number;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } else {
                input.nextLine();
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    public static String readText(String message) {
        while (true) {
            System.out.print(message);
            String text = input.nextLine().trim();
            if (text.isEmpty()) {
                System.out.println("This cannot be empty.");
            } else if (text.length() > MAX_TEXT_LENGTH) {
                System.out.println("Please use at most " + MAX_TEXT_LENGTH + " characters.");
            } else {
                return text;
            }
        }
    }

    public static double readCost(String message) {
        while (true) {
            System.out.print(message);
            if (input.hasNextDouble()) {
                double cost = input.nextDouble();
                input.nextLine();
                if (cost >= 0 && cost <= MAX_COST) {
                    return cost;
                }
                System.out.println("The cost must be between 0 and " + MAX_COST + ".");
            } else {
                input.nextLine();
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
