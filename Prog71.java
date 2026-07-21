import java.util.Scanner;

public class StatementFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get the main string
        System.out.print("Enter the main string: ");
        String mainString = scanner.nextLine();

        // Get the statement to find
        System.out.print("Enter the statement to search for: ");
        String statement = scanner.nextLine();

        // Check if the statement is in the main string
        if (mainString.contains(statement)) {
            System.out.println("The statement was found in the string.");
        } else {
            System.out.println("The statement was NOT found in the string.");
        }

        scanner.close();
    }
