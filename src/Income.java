public class Income extends Transaction {

    // Constructor
    public Income(double amount, String description) {
        super(amount, description, "Income");
    }

    // Override the transaction type
    @Override
    public String getType() {
        return "Income";
    }
}