public class ExpenseClassifier {

    // Keywords for each expense category
    private static final String[] food = {
        "starbucks", "coffee", "pizza", "groceries",
        "restaurant", "food", "chipotle", "lunch",
        "dinner", "breakfast", "supermarket", "snack"
    };

    private static final String[] transportation = {
        "uber", "lyft", "gas", "train", "parking",
        "bus", "toll", "fuel", "subway", "taxi"
    };

    private static final String[] entertainment = {
        "netflix", "spotify", "cinema", "concert",
        "movie", "gaming", "theater", "hulu"
    };

    private static final String[] education = {
        "tuition", "textbook", "school", "course",
        "books", "college", "university", "supplies"
    };

    private static final String[] shopping = {
        "zara", "amazon", "clothes", "shoes",
        "clothing", "makeup", "jacket", "shopping"
    };

    // Automatically classify an expense
    public static String classify(String description) {

        description = description.toLowerCase(
            java.util.Locale.ROOT
        );

        if (matchesCategory(description, food)) {
            return "Food";
        }

        if (matchesCategory(description, transportation)) {
            return "Transportation";
        }

        if (matchesCategory(description, entertainment)) {
            return "Entertainment";
        }

        if (matchesCategory(description, education)) {
            return "Education";
        }

        if (matchesCategory(description, shopping)) {
            return "Shopping";
        }

        // Default category
        return "Other";
    }

    // Check whether a description contains a keyword
    private static boolean matchesCategory(
            String description, String[] keywords) {

        for (String keyword : keywords) {
            if (description.matches(
                    ".*\\b" + keyword + "\\b.*")) {
                return true;
            }
        }

        return false;
    }
}