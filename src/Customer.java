import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Customer extends Person {
    private int customerId;
    private double balance;
    private String status;
    private String password;
    private ShoppingCart shoppingCart;
    private List<Order> orderHistory;

    public Customer(int personId, String name, String email, Date birthDate,
                    String phoneNo, int customerId, double balance,
                    String status, String password) {
        super(personId, name, email, birthDate, phoneNo);
        this.customerId = customerId;
        this.balance = balance;
        this.status = status;
        this.password = password;
        this.shoppingCart = new ShoppingCart(this);
        this.orderHistory = new ArrayList<>();
    }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public ShoppingCart getShoppingCart() { return shoppingCart; }
    public List<Order> getOrderHistory() { return orderHistory; }

    @Override
    public void displayInfo() {
        System.out.println("Customer ID: " + customerId + ", Name: " + name +
                ", Balance: $" + balance + ", Status: " + status);
    }

    public boolean validatePassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    public Order placeOrder() {
        if (shoppingCart.getItems().isEmpty()) {
            System.out.println("Shopping cart is empty!");
            return null;
        }

        double totalCost = shoppingCart.getTotal();
        if (balance < totalCost) {
            System.out.println("Insufficient balance!");
            return null;
        }

        Order newOrder = new Order(Order.generateOrderId(), this, new java.util.Date(), totalCost);

        for (Item item : shoppingCart.getItems().keySet()) {
            int quantity = shoppingCart.getItems().get(item);
            if (item.getStockAmount() >= quantity) {
                newOrder.addItem(item, quantity);
                item.updateStock(-quantity);
            } else {
                System.out.println("Insufficient stock for item: " + item.getItemId());
                return null;
            }
        }

        balance -= totalCost;
        orderHistory.add(newOrder);
        shoppingCart.clear();

        System.out.println("Order placed successfully! Order ID: " + newOrder.getOrderId());
        return newOrder;
    }

    public void addToCart(Item item, int quantity) {
        shoppingCart.addItem(item, quantity);
    }
}