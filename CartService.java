import java.util.ArrayList;
import java.util.List;

public class CartService {
    private List<CartItem> items;

    public CartService() {
        this.items = new ArrayList<>();
    }

    // TODO (Student Lab Task 2): Add stock validation using Product.getStock()
    public void addToCart(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }
        items.add(new CartItem(product, quantity));
        System.out.println("Added to cart: " + product.getName() + " (Qty: " + quantity + ")");
    }

    public List<CartItem> getItems() {
        return items;
    }

    public double calculateRawTotal() {
        double total = 0.0;
        for (CartItem item : items) {
            total += item.getItemTotal();
        }
        return total;
    }
}
