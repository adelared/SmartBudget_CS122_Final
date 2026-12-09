public class Transaction {

    // Instance variables
    private double amount;
    private String description;
    private String category;

    // Constructor
    public Transaction(double amount, String description, String category) {
        this.amount = amount;
        this.description = description;
        this.category = category;
    }

    // Getter for amount
    public double getAmount() {
        return amount;
    }

    // Getter for description
    public String getDescription() {
        return description;
    }

    // Getter for category
    public String getCategory() {
        return category;
    }

    // Method to identify the transaction type
    public String getType() {
        return "Transaction";
    }
}