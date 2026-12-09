public class Expense extends Transaction {

    // Constructor with automatic category classification
    public Expense(double amount, String description) {
        super(amount, description,
              ExpenseClassifier.classify(description));
    }

    // Override the transaction type
    @Override
    public String getType() {
        return "Expense";
    }
}