import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class Bazaar {
    private List<Person> userList;
    private List<Item> itemList;
    private List<Order> orderList;
    private List<Campaign> campaignList;
    private Person currentUser;
    private Scanner scanner;

    public Bazaar() {
        userList = new ArrayList<>();
        itemList = new ArrayList<>();
        orderList = new ArrayList<>();
        campaignList = new ArrayList<>();
        currentUser = null;
        scanner = new Scanner(System.in);

        initializeSampleData();
    }

    public List<Person> getUserList() { return userList; }
    public List<Item> getItemList() { return itemList; }
    public List<Order> getOrderList() { return orderList; }
    public List<Campaign> getCampaignList() { return campaignList; }
    public Person getCurrentUser() { return currentUser; }

    public void addUser(Person person) {
        userList.add(person);
    }

    public void addItem(Item item) {
        itemList.add(item);
    }

    public void addCampaign(Campaign campaign) {
        campaignList.add(campaign);
    }

    public Person login(String email, String password) {
        for (Person person : userList) {
            if (person.getEmail().equals(email)) {
                if (person instanceof Customer) {
                    Customer customer = (Customer) person;
                    if (customer.validatePassword(password)) {
                        currentUser = customer;
                        System.out.println("Login successful! Welcome " + customer.getName());
                        return customer;
                    }
                } else if (person instanceof Admin) {
                    Admin admin = (Admin) person;
                    if (admin.validatePassword(password)) {
                        currentUser = admin;
                        System.out.println("Login successful! Welcome Admin " + admin.getName());
                        return admin;
                    }
                } else if (person instanceof Employee) {
                    Employee employee = (Employee) person;
                    currentUser = employee;
                    System.out.println("Login successful! Welcome Employee " + employee.getName());
                    return employee;
                }
            }
        }
        System.out.println("Invalid email or password!");
        return null;
    }

    public void logout() {
        System.out.println("Goodbye, " + currentUser.getName() + "!");
        currentUser = null;
    }

    public Order createOrder(Customer customer) {
        if (!(currentUser instanceof Customer)) {
            System.out.println("Only customers can place orders!");
            return null;
        }

        Order order = customer.placeOrder();
        if (order != null) {
            orderList.add(order);
        }
        return order;
    }

    public void applyCampaignToOrder(Order order, Campaign campaign) {
        if (!campaign.isActive()) {
            System.out.println("Campaign is not active!");
            return;
        }

        double newTotal = 0;
        for (Map.Entry<Item, Integer> entry : order.getOrderItems().entrySet()) {
            Item item = entry.getKey();
            int quantity = entry.getValue();
            double discountedPrice = campaign.applyDiscount(item);
            newTotal += discountedPrice * quantity;
        }

        order.setTotalCost(newTotal);
        System.out.println("Campaign applied! New total: $" + newTotal);
    }

    public void addItemToCart(int customerId, int itemId, int quantity) {
        Customer customer = findCustomerById(customerId);
        Item item = findItemById(itemId);

        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        if (item == null) {
            System.out.println("Item not found!");
            return;
        }

        customer.addToCart(item, quantity);
    }

    public Customer findCustomerById(int customerId) {
        for (Person person : userList) {
            if (person instanceof Customer) {
                Customer customer = (Customer) person;
                if (customer.getCustomerId() == customerId) {
                    return customer;
                }
            }
        }
        return null;
    }

    public Item findItemById(int itemId) {
        for (Item item : itemList) {
            if (item.getItemId() == itemId) {
                return item;
            }
        }
        return null;
    }

    public Campaign findCampaignById(int campaignId) {
        for (Campaign campaign : campaignList) {
            if (campaign.getCampaignId() == campaignId) {
                return campaign;
            }
        }
        return null;
    }

    public void displayAllItems() {
        System.out.println("\n=== Available Items ===");
        if (itemList.isEmpty()) {
            System.out.println("No items available.");
        } else {
            for (Item item : itemList) {
                System.out.println(item);
            }
        }
    }

    public void displayActiveCampaigns() {
        System.out.println("\n=== Active Campaigns ===");
        boolean hasActive = false;
        for (Campaign campaign : campaignList) {
            if (campaign.isActive()) {
                System.out.println(campaign);
                hasActive = true;
            }
        }
        if (!hasActive) {
            System.out.println("No active campaigns.");
        }
    }

    private void initializeSampleData() {
        itemList.add(new Item(1, 19.99, 50, "Electronics"));
        itemList.add(new Item(2, 9.99, 100, "Clothing"));
        itemList.add(new Item(3, 5.49, 200, "Food"));
        itemList.add(new Item(4, 29.99, 30, "Electronics"));
        itemList.add(new Item(5, 15.99, 80, "Books"));
        itemList.add(new Item(6, 49.99, 25, "Home Appliances"));

        Calendar cal = Calendar.getInstance();
        cal.set(1990, Calendar.MAY, 15);
        Customer customer1 = new Customer(101, "Ayşe Sena", "aysesena@email.com",
                cal.getTime(), "555-1234", 1001, 500.0, "Active", "123");

        cal.set(1995, Calendar.AUGUST, 22);
        Customer customer2 = new Customer(102, "Derman Dilara", "dermandilara@email.com",
                cal.getTime(), "555-5678", 1002, 300.0, "Active", "123");

        userList.add(customer1);
        userList.add(customer2);

        cal.set(1985, Calendar.JANUARY, 10);
        Admin admin = new Admin(201, "Asel Ece", "aselece@mybazaar.com",
                cal.getTime(), "555-9999", "123");
        userList.add(admin);

        cal.set(1992, Calendar.MARCH, 30);
        Employee employee = new Employee(301, "Ahmet Ahmetoglu", "ahmetahmetoglu@mybazaar.com",
                cal.getTime(), "555-1111", 50000.0);
        userList.add(employee);

        cal.set(1988, Calendar.NOVEMBER, 5);
        Technician technician = new Technician(401, "Harry Potter", "harrypotter@mybazaar.com",
                cal.getTime(), "555-2222", 60000.0, true);
        userList.add(technician);

        cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, -5);
        Date startDate = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 30);
        Date endDate = cal.getTime();

        campaignList.add(new Campaign(1, startDate, endDate, "Electronics", 0.15));
        campaignList.add(new Campaign(2, startDate, endDate, "Clothing", 0.10));

        cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 10);
        Date futureStart = cal.getTime();
        cal.add(Calendar.DAY_OF_MONTH, 20);
        Date futureEnd = cal.getTime();
        campaignList.add(new Campaign(3, futureStart, futureEnd, "Books", 0.20));
    }

    public void run() {
        System.out.println("=== Welcome to MyBazaar E-commerce System ===");

        boolean running = true;
        while (running) {
            if (currentUser == null) {
                showMainMenu();
            } else if (currentUser instanceof Customer) {
                showCustomerMenu();
            } else if (currentUser instanceof Admin) {
                showAdminMenu();
            } else if (currentUser instanceof Employee) {
                showEmployeeMenu();
            }
        }
        scanner.close();
    }

    private void showMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Login");
        System.out.println("2. Register as Customer");
        System.out.println("3. View Products");
        System.out.println("4. View Campaigns");
        System.out.println("5. Exit");
        System.out.print("Your choice (1-5): ");

        int choice = getIntInput(1, 5);

        switch (choice) {
            case 1:
                loginMenu();
                break;
            case 2:
                registerCustomer();
                break;
            case 3:
                displayAllItems();
                break;
            case 4:
                displayActiveCampaigns();
                break;
            case 5:
                System.out.println("Thank you for using MyBazaar. Goodbye!");
                System.exit(0);
                break;
        }
    }

    private void showCustomerMenu() {
        Customer customer = (Customer) currentUser;

        System.out.println("\n=== CUSTOMER PANEL ===");
        System.out.println("Welcome, " + customer.getName());
        System.out.println("Balance: $" + customer.getBalance());
        System.out.println("1. View Products");
        System.out.println("2. View My Cart");
        System.out.println("3. Add Item to Cart");
        System.out.println("4. Place Order");
        System.out.println("5. My Order History");
        System.out.println("6. View Campaigns");
        System.out.println("7. View My Info");
        System.out.println("8. Logout");
        System.out.print("Your choice (1-8): ");

        int choice = getIntInput(1, 8);

        switch (choice) {
            case 1:
                displayAllItems();
                break;
            case 2:
                customer.getShoppingCart().displayCart();
                break;
            case 3:
                addItemToCartMenu(customer);
                break;
            case 4:
                Order order = createOrder(customer);
                if (order != null) {
                    order.displayOrderDetails();
                    System.out.print("\nApply campaign? (Y/N): ");
                    String applyCampaign = scanner.next();
                    if (applyCampaign.equalsIgnoreCase("Y")) {
                        applyCampaignMenu(order);
                    }
                }
                break;
            case 5:
                displayOrderHistory(customer);
                break;
            case 6:
                displayActiveCampaigns();
                break;
            case 7:
                customer.displayInfo();
                break;
            case 8:
                logout();
                break;
        }
    }

    private void showAdminMenu() {
        Admin admin = (Admin) currentUser;

        System.out.println("\n=== ADMIN PANEL ===");
        System.out.println("Welcome, " + admin.getName());
        System.out.println("1. View All Users");
        System.out.println("2. Add New Product");
        System.out.println("3. Add New Campaign");
        System.out.println("4. View All Orders");
        System.out.println("5. Update Stock");
        System.out.println("6. View Statistics");
        System.out.println("7. Logout");
        System.out.print("Your choice (1-7): ");

        int choice = getIntInput(1, 7);

        switch (choice) {
            case 1:
                displayAllUsers();
                break;
            case 2:
                addNewItem();
                break;
            case 3:
                addNewCampaign();
                break;
            case 4:
                displayAllOrders();
                break;
            case 5:
                updateStockMenu();
                break;
            case 6:
                displayStatistics();
                break;
            case 7:
                logout();
                break;
        }
    }

    private void showEmployeeMenu() {
        Employee employee = (Employee) currentUser;

        System.out.println("\n=== EMPLOYEE PANEL ===");
        System.out.println("Welcome, " + employee.getName());
        System.out.println("Salary: $" + employee.getSalary());
        System.out.println("1. View Products");
        System.out.println("2. View Stock Status");
        System.out.println("3. View Active Campaigns");
        System.out.println("4. Logout");
        System.out.print("Your choice (1-4): ");

        int choice = getIntInput(1, 4);

        switch (choice) {
            case 1:
                displayAllItems();
                break;
            case 2:
                displayStockStatus();
                break;
            case 3:
                displayActiveCampaigns();
                break;
            case 4:
                logout();
                break;
        }
    }

    private void loginMenu() {
        System.out.println("\n=== LOGIN ===");
        System.out.print("Email: ");
        String email = scanner.next();
        System.out.print("Password: ");
        String password = scanner.next();

        login(email, password);
    }

    private void registerCustomer() {
        System.out.println("\n=== NEW CUSTOMER REGISTRATION ===");

        System.out.print("Full Name: ");
        scanner.nextLine();
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.next();

        System.out.print("Birth Date (DD/MM/YYYY): ");
        String birthDateStr = scanner.next();
        Date birthDate = parseDate(birthDateStr);

        System.out.print("Phone: ");
        String phone = scanner.next();

        System.out.print("Password: ");
        String password = scanner.next();

        System.out.print("Initial Balance: $");
        double balance = getDoubleInput(0, 10000);

        int customerId = 2000 + userList.size() + 1;
        int personId = 1000 + userList.size() + 1;

        Customer newCustomer = new Customer(personId, name, email, birthDate,
                phone, customerId, balance, "Active", password);

        userList.add(newCustomer);
        System.out.println("Registration successful! Your Customer ID: " + customerId);
        System.out.println("Please login with your email and password.");
    }

    private void addItemToCartMenu(Customer customer) {
        System.out.println("\n=== ADD ITEM TO CART ===");
        displayAllItems();

        System.out.print("\nItem ID: ");
        int itemId = getIntInput(1, Integer.MAX_VALUE);

        Item item = findItemById(itemId);
        if (item == null) {
            System.out.println("Item not found!");
            return;
        }

        System.out.print("Quantity (Available: " + item.getStockAmount() + "): ");
        int quantity = getIntInput(1, item.getStockAmount());

        customer.addToCart(item, quantity);
    }

    private void applyCampaignMenu(Order order) {
        System.out.println("\n=== APPLY CAMPAIGN ===");
        displayActiveCampaigns();

        System.out.print("Campaign ID (0: Cancel): ");
        int campaignId = getIntInput(0, Integer.MAX_VALUE);

        if (campaignId == 0) return;

        Campaign campaign = findCampaignById(campaignId);
        if (campaign != null) {
            applyCampaignToOrder(order, campaign);
            order.displayOrderDetails();
        } else {
            System.out.println("Campaign not found!");
        }
    }

    private void displayOrderHistory(Customer customer) {
        System.out.println("\n=== ORDER HISTORY ===");
        if (customer.getOrderHistory().isEmpty()) {
            System.out.println("No orders yet.");
        } else {
            for (Order order : customer.getOrderHistory()) {
                order.displayOrderDetails();
                System.out.println("----------------------");
            }
        }
    }

    private void displayAllUsers() {
        System.out.println("\n=== ALL USERS ===");
        if (userList.isEmpty()) {
            System.out.println("No users registered.");
        } else {
            for (Person person : userList) {
                person.displayInfo();
            }
        }
    }

    private void addNewItem() {
        System.out.println("\n=== ADD NEW PRODUCT ===");

        System.out.print("Product Name/Type: ");
        scanner.nextLine();
        String itemType = scanner.nextLine();

        System.out.print("Price: $");
        double price = getDoubleInput(0.01, 10000);

        System.out.print("Stock Quantity: ");
        int stock = getIntInput(0, 10000);

        int itemId = itemList.size() + 1;
        Item newItem = new Item(itemId, price, stock, itemType);
        itemList.add(newItem);

        System.out.println("Product added successfully! ID: " + itemId);
    }

    private void addNewCampaign() {
        System.out.println("\n=== ADD NEW CAMPAIGN ===");

        System.out.print("Product Type: ");
        scanner.nextLine();
        String itemType = scanner.nextLine();

        System.out.print("Discount Rate (%): ");
        double discountPercent = getDoubleInput(0, 100);
        double discountRate = discountPercent / 100;

        System.out.print("Start Date (DD/MM/YYYY): ");
        String startStr = scanner.next();
        Date startDate = parseDate(startStr);

        System.out.print("End Date (DD/MM/YYYY): ");
        String endStr = scanner.next();
        Date endDate = parseDate(endStr);

        int campaignId = campaignList.size() + 1;
        Campaign newCampaign = new Campaign(campaignId, startDate, endDate, itemType, discountRate);
        campaignList.add(newCampaign);

        System.out.println("Campaign added successfully! ID: " + campaignId);
    }

    private void displayAllOrders() {
        System.out.println("\n=== ALL ORDERS ===");
        if (orderList.isEmpty()) {
            System.out.println("No orders yet.");
        } else {
            for (Order order : orderList) {
                order.displayOrderDetails();
                System.out.println("----------------------");
            }
        }
    }

    private void updateStockMenu() {
        System.out.println("\n=== UPDATE STOCK ===");
        displayAllItems();

        System.out.print("\nItem ID: ");
        int itemId = getIntInput(1, Integer.MAX_VALUE);

        Item item = findItemById(itemId);
        if (item == null) {
            System.out.println("Item not found!");
            return;
        }

        System.out.println("Current stock: " + item.getStockAmount());
        System.out.print("Quantity to add (negative to remove): ");
        int amount = getIntInput(-1000, 1000);

        item.updateStock(amount);
        System.out.println("Stock updated! New stock: " + item.getStockAmount());
    }

    private void displayStockStatus() {
        System.out.println("\n=== STOCK STATUS ===");
        System.out.println("ID\tType\t\t\tPrice\tStock");
        System.out.println("------------------------------------------------");
        for (Item item : itemList) {
            String type = item.getItemType();
            if (type.length() > 15) {
                type = type.substring(0, 12) + "...";
            }
            System.out.printf("%d\t%-15s\t$%.2f\t%d%n",
                    item.getItemId(),
                    type,
                    item.getPrice(),
                    item.getStockAmount());
        }
    }

    private void displayStatistics() {
        System.out.println("\n=== SYSTEM STATISTICS ===");
        System.out.println("Total Users: " + userList.size());

        int customerCount = 0;
        for (Person person : userList) {
            if (person instanceof Customer) customerCount++;
        }
        System.out.println("Total Customers: " + customerCount);

        System.out.println("Total Products: " + itemList.size());
        System.out.println("Total Orders: " + orderList.size());
        System.out.println("Total Campaigns: " + campaignList.size());

        double totalRevenue = 0;
        for (Order order : orderList) {
            totalRevenue += order.getTotalCost();
        }
        System.out.printf("Total Revenue: $%.2f%n", totalRevenue);
    }

    private int getIntInput(int min, int max) {
        while (true) {
            try {
                int input = scanner.nextInt();
                if (input >= min && input <= max) {
                    return input;
                } else {
                    System.out.print("Please enter a value between " + min + " and " + max + ": ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Invalid input! Please enter a number: ");
                scanner.next();
            }
        }
    }

    private double getDoubleInput(double min, double max) {
        while (true) {
            try {
                double input = scanner.nextDouble();
                if (input >= min && input <= max) {
                    return input;
                } else {
                    System.out.print("Please enter a value between " + min + " and " + max + ": ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Invalid input! Please enter a number: ");
                scanner.next();
            }
        }
    }

    private Date parseDate(String dateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            return sdf.parse(dateStr);
        } catch (ParseException e) {
            System.out.println("Invalid date format! Using today's date.");
            return new Date();
        }
    }

    public static void main(String[] args) {
        MyBazaar system = new MyBazaar();
        system.run();
    }
}