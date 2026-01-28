import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Order {
    private static int orderCounter = 1000;

    private int orderId;
    private Customer customer;
    private Date orderDate;
    private double totalCost;
    private Map<Item, Integer> orderItems;

    public Order(int orderId, Customer customer, Date orderDate, double totalCost) {
        this.orderId = orderId;
        this.customer = customer;
        this.orderDate = orderDate;
        this.totalCost = totalCost;
        this.orderItems = new HashMap<>();
    }

    public static int generateOrderId() {
        return ++orderCounter;
    }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }

    public double getTotalCost() { return totalCost; }
    public void setTotalCost(double totalCost) { this.totalCost = totalCost; }

    public Map<Item, Integer> getOrderItems() { return orderItems; }

    public void addItem(Item item, int quantity) {
        orderItems.put(item, quantity);
    }

    public double calculateTotal() {
        double total = 0;
        for (Map.Entry<Item, Integer> entry : orderItems.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        this.totalCost = total;
        return total;
    }

    public void displayOrderDetails() {
        System.out.println("\n=== Order Details ===");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Date: " + orderDate);
        System.out.println("Items:");

        for (Map.Entry<Item, Integer> entry : orderItems.entrySet()) {
            Item item = entry.getKey();
            int quantity = entry.getValue();
            double subtotal = item.getPrice() * quantity;
            System.out.printf("  %s x%d = $%.2f%n", item.getItemType(), quantity, subtotal);
        }

        System.out.printf("Total Cost: $%.2f%n", totalCost);
    }
}