import java.util.Date;

public class Campaign {
    private int campaignId;
    private Date startDate;
    private Date endDate;
    private String itemType;
    private double discountRate;

    public Campaign(int campaignId, Date startDate, Date endDate,
                    String itemType, double discountRate) {
        this.campaignId = campaignId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.itemType = itemType;
        this.discountRate = discountRate;
    }

    public int getCampaignId() { return campaignId; }
    public void setCampaignId(int campaignId) { this.campaignId = campaignId; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public String getItemType() { return itemType; }
    public void setItemType(String itemType) { this.itemType = itemType; }

    public double getDiscountRate() { return discountRate; }
    public void setDiscountRate(double discountRate) { this.discountRate = discountRate; }

    public boolean isActive() {
        Date now = new Date();
        return now.after(startDate) && now.before(endDate);
    }

    public double applyDiscount(Item item) {
        if (isActive() && item.getItemType().equalsIgnoreCase(itemType)) {
            return item.getPrice() * (1 - discountRate);
        }
        return item.getPrice();
    }

    @Override
    public String toString() {
        return "Campaign ID: " + campaignId + ", Type: " + itemType +
                ", Discount: " + (discountRate * 100) + "%, Active: " + isActive();
    }
}