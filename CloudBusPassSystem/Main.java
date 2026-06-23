import java.io.PrintStream;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        System.setOut(new PrintStream(System.out, true, "UTF-8"));

        Scanner sc = new Scanner(System.in);

        BusPassSystem system = new BusPassSystem();

        while (true) {

            System.out.println("\n1.Book Pass");
            System.out.println("2.View Passes");
            System.out.println("3.Exit");
            System.out.print("Choice: ");

            String choiceLine = sc.nextLine().trim();
            int choice;

            try {
                choice = Integer.parseInt(choiceLine);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid menu option.");
                continue;
            }

            if (choice == 1) {

                int userId = readPositiveInt(sc, "User ID: ");

                System.out.print("User Name: ");
                String userName = sc.nextLine();
                if (userName.trim().isEmpty()) {
                    System.out.println("Error: Name cannot be empty");
                    continue;
                }

                User user = new User(userId, userName);

                int passId = readPositiveInt(sc, "Pass ID: ");

                System.out.print("Source: ");
                String source = sc.nextLine();
                if (source.trim().isEmpty()) {
                    System.out.println("Error: Source cannot be empty");
                    continue;
                }

                System.out.print("Destination: ");
                String destination = sc.nextLine();
                if (destination.trim().isEmpty()) {
                    System.out.println("Error: Destination cannot be empty");
                    continue;
                }

                double fare = readNonNegativeDouble(sc, "Fare: ");

                system.bookPass(passId, source, destination, fare, user);
            } else if (choice == 2) {

                system.showPasses();
            } else if (choice == 3) {

                break;
            } else {

                System.out.println("Error: Invalid choice. Enter 1, 2, or 3.");
            }
        }

        sc.close();
    }

    private static int readPositiveInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value <= 0) {
                    System.out.println("Error: Value must be a positive integer.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer.");
            }
        }
    }

    private static double readNonNegativeDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                double value = Double.parseDouble(line);
                if (value < 0) {
                    System.out.println("Error: Fare cannot be negative.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
    }
}