public class BudgetManager {

    private static final String[] CATEGORIES = {
        "Food",
        "Transportation",
        "Entertainment",
        "Education",
        "Shopping",
        "Other"
    };

    private static final int MAX_TRANSACTIONS = 100;
    private Transaction[] transactions;
    private int transactionCount;

    private double[] budgets;

    public BudgetManager() {
        transactions = new Transaction[MAX_TRANSACTIONS];
        transactionCount = 0;
        budgets = new double[CATEGORIES.length];

        for (int i = 0; i < budgets.length; i++) {
            budgets[i] = 0.0;
        }
    }


    public boolean addTransaction(Transaction transaction) {
        if (transactionCount >= MAX_TRANSACTIONS) {
            System.out.println(
                "Transaction storage is full. Cannot add more."
            );
            return false;
        }

        transactions[transactionCount] = transaction;
        transactionCount++;
        return true;
    }


    public double getTotalIncome() {
        double total = 0.0;
        for (int i = 0; i < transactionCount; i++) {
            if (transactions[i] instanceof Income) {
                total += transactions[i].getAmount();
            }
        }
        return total;
    }

    public double getTotalExpenses() {
        double total = 0.0;
        for (int i = 0; i < transactionCount; i++) {
            if (transactions[i] instanceof Expense) {
                total += transactions[i].getAmount();
            }
        }
        return total;
    }

    public double getBalance() {
        return getTotalIncome() - getTotalExpenses();
    }


    public boolean isValidCategory(String category) {
        return findCategoryIndex(category) >= 0;
    }

    public void setBudget(String category, double limit) {
        int index = findCategoryIndex(category);
        if (index >= 0) {
            budgets[index] = limit;
        }
    }

    public double getBudget(String category) {
        int index = findCategoryIndex(category);
        if (index >= 0) {
            return budgets[index];
        }
        return 0.0;
    }

    public double getCategorySpending(String category) {
        double total = 0.0;
        for (int i = 0; i < transactionCount; i++) {
            if (transactions[i] instanceof Expense
                    && transactions[i].getCategory().equalsIgnoreCase(category)) {
                total += transactions[i].getAmount();
            }
        }
        return total;
    }


    public void printTransactions() {
        if (transactionCount == 0) {
            System.out.println("No transactions recorded yet.");
            return;
        }

        System.out.println("===== TRANSACTION HISTORY =====");
        for (int i = 0; i < transactionCount; i++) {
            Transaction t = transactions[i];

            System.out.println("Type: " + t.getType());
            System.out.printf("Amount: $%.2f%n", t.getAmount());
            System.out.println("Description: " + t.getDescription());
            System.out.println("Category: " + t.getCategory());
            System.out.println("--------------------------");
        }
    }

    public void printBalance() {
        System.out.println("===== BALANCE SUMMARY =====");
        System.out.printf("Total income:   $%.2f%n", getTotalIncome());
        System.out.printf("Total expenses: $%.2f%n", getTotalExpenses());
        System.out.printf("Current balance:$%.2f%n", getBalance());
    }

    public void printSpendingReport() {
        System.out.println("===== SPENDING REPORT =====");

        if (transactionCount == 0) {
            System.out.println("No transactions recorded yet.");
            return;
        }

        for (int i = 0; i < CATEGORIES.length; i++) {
            String category = CATEGORIES[i];
            double spent = getCategorySpending(category);
            double budget = budgets[i];

            System.out.printf("%-15s spent: $%.2f", category, spent);

            if (budget > 0) {
                System.out.printf("   budget: $%.2f", budget);

                if (spent > budget) {
                    System.out.printf(
                        "   ** OVER BUDGET by $%.2f **",
                        spent - budget
                    );
                } else {
                    System.out.printf(
                        "   remaining: $%.2f",
                        budget - spent
                    );
                }
            }

            System.out.println();
        }

        System.out.println("--------------------------");
        System.out.printf("Total expenses: $%.2f%n", getTotalExpenses());

        boolean warned = false;
        for (int i = 0; i < CATEGORIES.length; i++) {
            if (budgets[i] > 0
                    && getCategorySpending(CATEGORIES[i]) > budgets[i]) {
                if (!warned) {
                    System.out.println("WARNING: Over budget in:");
                    warned = true;
                }
                System.out.println("  - " + CATEGORIES[i]);
            }
        }
    }


    private int findCategoryIndex(String category) {
        if (category == null) {
            return -1;
        }
        for (int i = 0; i < CATEGORIES.length; i++) {
            if (CATEGORIES[i].equalsIgnoreCase(category.trim())) {
                return i;
            }
        }
        return -1;
    }
}