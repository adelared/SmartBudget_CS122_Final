import java.util.Scanner;

public class TestTransactions {

    public static void main(String[] args) {

        // Test income and all six expense categories
        Transaction[] transactions = {
            new Income(500.00, "Paycheck"),
            new Expense(6.50, "Starbucks coffee"),
            new Expense(15.00, "Uber ride"),
            new Expense(12.99, "Netflix subscription"),
            new Expense(75.00, "Java textbook"),
            new Expense(45.00, "Zara jacket"),
            new Expense(30.00, "Phone repair")
        };

        System.out.println("===== TRANSACTION TEST =====");

        for (Transaction transaction : transactions) {

            System.out.println(
                "Type: " + transaction.getType()
            );

            System.out.printf(
                "Amount: $%.2f%n", transaction.getAmount()
            );

            System.out.println(
                "Description: " + transaction.getDescription()
            );

            System.out.println(
                "Category: " + transaction.getCategory()
            );

            System.out.println("--------------------");
        }

        // Test user input and validation
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== INPUT VALIDATION TEST =====");

        Expense expense = InputHandler.readExpense(scanner);

        System.out.println("Expense created successfully!");

        System.out.printf(
            "Amount: $%.2f%n", expense.getAmount()
        );

        System.out.println(
            "Description: " + expense.getDescription()
        );

        System.out.println(
            "Category: " + expense.getCategory()
        );

        scanner.close();
    }
}