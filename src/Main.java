import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BudgetManager budgetManager = new BudgetManager();
        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputHandler.readMenuChoice(scanner, 1, 7);
            System.out.println();
            switch (choice) {
                case 1:
                    addIncome(scanner, budgetManager);
                    break;
                case 2:
                    addExpense(scanner, budgetManager);
                    break;
                case 3:
                    budgetManager.printTransactions();
                    break;
                case 4:
                    budgetManager.printBalance();
                    break;
                case 5:
                    setBudget(scanner, budgetManager);
                    break;
                case 6:
                    budgetManager.printSpendingReport();
                    break;
                case 7:
                    running = false;
                    System.out.println("Goodbye! Thanks for using SmartBudget.");
                    break;
                default:
                    System.out.println("Invalid selection.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== SmartBudget =====");
        System.out.println("1. Add income");
        System.out.println("2. Add expense");
        System.out.println("3. View transactions");
        System.out.println("4. View balance");
        System.out.println("5. Set category budget");
        System.out.println("6. View spending report");
        System.out.println("7. Exit");
    }

    private static void addIncome(Scanner scanner, BudgetManager budgetManager) {
        Income income = InputHandler.readIncome(scanner);
        if (budgetManager.addTransaction(income)) {
            System.out.println("Income added successfully!");
        }
    }

    private static void addExpense(Scanner scanner, BudgetManager budgetManager) {
        Expense expense = InputHandler.readExpense(scanner);
        if (budgetManager.addTransaction(expense)) {
            System.out.println("Expense added successfully!");
            double budget = budgetManager.getBudget(expense.getCategory());
            if (budget > 0) {
                double spent = budgetManager.getCategorySpending(
                        expense.getCategory()
                );
                if (spent > budget) {
                    System.out.printf(
                            "WARNING: %s is over budget by $%.2f!%n",
                            expense.getCategory(),
                            spent - budget
                    );
                }
            }
        }
    }

    private static void setBudget(Scanner scanner, BudgetManager budgetManager) {
        System.out.println("===== SET CATEGORY BUDGET =====");
        String category;
        while (true) {
            System.out.print("Enter category (Food, Transportation, "
                    + "Entertainment, Education, Shopping, Other): ");
            category = scanner.nextLine().trim();
            if (budgetManager.isValidCategory(category)) {
                break;
            }
            System.out.println(
                    "Invalid category. Please try one of the listed categories."
            );
        }
        double limit = InputHandler.readAmount(scanner);
        budgetManager.setBudget(category, limit);
        System.out.printf(
                "Budget of $%.2f set for %s.%n",
                limit,
                capitalize(category)
        );
    }

    private static String capitalize(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return text.substring(0, 1).toUpperCase()
                + text.substring(1).toLowerCase();
    }
}
