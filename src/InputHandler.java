import java.util.Scanner;

public class InputHandler {

    // Read and validate a positive amount
    public static double readAmount(Scanner scanner) {

        while (true) {
            System.out.print("Enter amount: $");
            String input = scanner.nextLine().trim();

            try {
                double amount = Double.parseDouble(input);

                if (amount > 0 && Double.isFinite(amount)) {
                    return amount;
                }

                System.out.println(
                    "Amount must be greater than zero."
                );

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input. Please enter a valid number."
                );
            }
        }
    }

    // Read and validate a description
    public static String readDescription(Scanner scanner) {

        while (true) {
            System.out.print("Enter description: ");
            String description = scanner.nextLine().trim();

            if (!description.isEmpty()) {
                return description;
            }

            System.out.println(
                "Description cannot be empty."
            );
        }
    }

    // Read and validate a menu selection
    public static int readMenuChoice(
            Scanner scanner, int min, int max) {

        while (true) {
            System.out.print("Select an option: ");
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);

                if (choice >= min && choice <= max) {
                    return choice;
                }

                System.out.println(
                    "Please select a number between "
                    + min + " and " + max + "."
                );

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid selection. Please enter a number."
                );
            }
        }
    }

    // Create an income transaction
    public static Income readIncome(Scanner scanner) {

        double amount = readAmount(scanner);
        String description = readDescription(scanner);

        return new Income(amount, description);
    }

    // Create an expense with automatic classification
    public static Expense readExpense(Scanner scanner) {

        double amount = readAmount(scanner);
        String description = readDescription(scanner);

        Expense expense = new Expense(amount, description);

        System.out.println(
            "Detected category: " + expense.getCategory()
        );

        return expense;
    }
}