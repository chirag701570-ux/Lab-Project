public class Main {
    public static void main(String[] args) {
        // Sample Products
        Product laptop = new Product(101, "Gaming Laptop", 75000.0, 5);
        Product mouse = new Product(102, "Wireless Mouse", 1500.0, 10);
        Product keyboard = new Product(103, "Mechanical Keyboard", 3500.0, 2);

        // Sample User (Prime Member)
        User user = new User(1, "Aarav Sharma", true);

        // Cart Operations
        CartService cart = new CartService();
        cart.addToCart(laptop, 1);
        cart.addToCart(mouse, 2);
        
        // Notice: Keyboard stock is only 2, but current code allows adding 5!
        cart.addToCart(keyboard, 5);

        System.out.println("\n--- Basic Cart Summary ---");
        System.out.println("Customer: " + user.getName() + " (Prime: " + user.isPrimeMember() + ")");
        System.out.println("Total Items: " + cart.getItems().size());
        System.out.println("Raw Total Amount: Rs. " + cart.calculateRawTotal());
        
        // TODO (Student Lab Task 1 & 3): Integrate DiscountService and InvoicePrinter here
    }
}
