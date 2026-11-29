package main.carcompanymanagementsystem.model;

public class SalesSummary {
    private int summaryId;
    private int totalBookings;
    private double totalRevenue;

    public SalesSummary(int summaryId) {
        this.summaryId = summaryId;
        this.totalBookings = 0;
        this.totalRevenue = 0;
    }

    public int getSummaryId() {
        return summaryId;
    }

    public int getTotalBookings() {
        return totalBookings;
    }

    public void addSale(double amount) {
        totalBookings++;
        totalRevenue = totalRevenue + amount;
    }

    public double calculateTotal() {
        return totalRevenue;
    }

    public double getAverageSale() {
        if (totalBookings == 0) {
            return 0;
        }
        return totalRevenue / totalBookings;
    }
}
