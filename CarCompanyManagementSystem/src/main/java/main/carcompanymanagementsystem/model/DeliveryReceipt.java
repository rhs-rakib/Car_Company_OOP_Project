package main.carcompanymanagementsystem.model;

import java.time.LocalDate;

public class DeliveryReceipt {
    private int receiptId;
    private int deliveryId;
    private String receivedBy;
    private String receivedDate;

    public DeliveryReceipt(int receiptId, int deliveryId, String receivedBy) {
        this.receiptId = receiptId;
        this.deliveryId = deliveryId;
        this.receivedBy = receivedBy;
        this.receivedDate = "";
    }

    public int getReceiptId() {
        return receiptId;
    }

    public int getDeliveryId() {
        return deliveryId;
    }

    public String getReceivedBy() {
        return receivedBy;
    }

    public String getReceivedDate() {
        return receivedDate;
    }

    public void confirmReceipt() {
        receivedDate = LocalDate.now().toString();
    }

    public String toFileString() {
        return receiptId + "," + deliveryId + "," + receivedBy + "," + receivedDate;
    }
}
