public class Main {
    public static void main(String[] args) {
        // Create a product instance
        Product product = new Product("P001", "Laptop", 1200.00, 10, "Electronics");

        // Display product details
        System.out.println("Initial Product Details:");
        product.displayProductDetails();

        // Add stock
        System.out.println("\nAdding Stock:");
        product.addStock(5);

        // Sell product
        System.out.println("\nSelling Product:");
        product.sellProduct(3);

        // Apply discount
        System.out.println("\nApplying Discount:");
        product.applyDiscount(10);

        // Check stock availability
        System.out.println("\nChecking Stock Availability:");
        if (product.isStockAvailable()) {
            System.out.println("Stock is available.");
        } else {
            System.out.println("Stock is not available.");
        }

        // Display updated product details
        System.out.println("\nUpdated Product Details:");
        product.displayProductDetails();
    }
}