public class Product {
    private String productId;
    private String productName;
    private double price;
    private int stock;
    private String category;

    // Constructor
    public Product(String productId, String productName, double price, int stock, String category) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    // Method to add stock
    public void addStock(int quantity) {
        if (quantity > 0) {
            this.stock += quantity;
            System.out.println(quantity + " items added. New stock: " + this.stock);
        } else {
            System.out.println("Invalid quantity to add.");
        }
    }

    // Method to sell a product
    public void sellProduct(int quantity) {
        if (quantity > 0 && quantity <= this.stock) {
            this.stock -= quantity;
            System.out.println(quantity + " items sold. Remaining stock: " + this.stock);
        } else {
            System.out.println("Invalid quantity to sell or insufficient stock.");
        }
    }

    // Method to display product details
    public void displayProductDetails() {
        System.out.println("Product ID: " + this.productId);
        System.out.println("Product Name: " + this.productName);
        System.out.println("Price: $" + this.price);
        System.out.println("Stock: " + this.stock);
        System.out.println("Category: " + this.category);
    }

    // Method to apply a discount to the product price
    public void applyDiscount(double discountPercentage) {
        if (discountPercentage > 0 && discountPercentage <= 100) {
            this.price -= this.price * (discountPercentage / 100);
            System.out.println("Discount applied. New price: $" + this.price);
        } else {
            System.out.println("Invalid discount percentage.");
        }
    }

    // Method to check stock availability
    public boolean isStockAvailable() {
        return this.stock > 0;
    }
}