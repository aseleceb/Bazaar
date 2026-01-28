public class Item {
    private int itemId;
    private double price;
    private int stockAmount;
    private String itemType;

    public Item(int itemId, double price, int stockAmount, String itemType) {
        this.itemId = itemId;
        this.price = price;
        this.stockAmount = stockAmount;
        this.itemType = itemType;
    }

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStockAmount() { return stockAmount; }
    public void setStockAmount(int stockAmount) { this.stockAmount = stockAmount; }

    public String getItemType() { return itemType; }
    public void setItemType(String itemType) { this.itemType = itemType; }

    public void updateStock(int amount) {
        this.stockAmount += amount;
        if (this.stockAmount < 0) {
            this.stockAmount = 0;
        }
    }

    @Override
    public String toString() {
        return "Item ID: " + itemId + ", Type: " + itemType +
                ", Price: $" + price + ", Stock: " + stockAmount;
    }
}