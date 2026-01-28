import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private static int cartCounter = 0;

    private int cartId;
    private Customer customer;
    private Map<Item, Integer> items;

    public ShoppingCart(Customer customer) {
        this.cartId = ++cartCounter;
        this.customer = customer;
        this.items = new HashMap<>();
    }

    public int getCartId() { return cartId; }
    public Customer getCustomer() { return customer; }
    public Map<Item, Integer> getItems() { return items; }

    public void addItem(Item item, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be positive!");
            return;
        }

        if (item.getStockAmount() < quantity) {
            System.out.println("Insufficient stock! Available: " + item.getStockAmount());
            return;
        }

        items.put(item, items.getOrDefault(item, 0) + quantity);
        System.out.println("Added " + quantity + " of " + item.getItemType() + " to cart.");
    }

    public void removeItem(Item item, int quantity) {
        if (!items.containsKey(item)) {
            System.out.println("Item not in cart!");
            return;
        }

        int currentQuantity = items.get(item);
        if (quantity >= currentQuantity) {
            items.remove(item);
        } else {
            items.put(item, currentQuantity - quantity);
        }
    }

    public double getTotal() {
        double total = 0;
        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    public void clear() {
        items.clear();
    }

    public void displayCart() {
        System.out.println("\n=== Shopping Cart (ID: " + cartId + ") ===");
        System.out.println("Customer: " + customer.getName());

        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            Item item = entry.getKey();
            int quantity = entry.getValue();
            double subtotal = item.getPrice() * quantity;
            System.out.printf("  %s x%d = $%.2f%n", item.getItemType(), quantity, subtotal);
        }

        System.out.printf("Total: $%.2f%n", getTotal());
    }
}