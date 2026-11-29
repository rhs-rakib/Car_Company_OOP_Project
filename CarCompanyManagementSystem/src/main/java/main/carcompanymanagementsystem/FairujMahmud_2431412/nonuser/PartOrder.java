package main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser;

import java.io.Serializable;
import java.time.LocalDate;

public class PartOrder implements Serializable {

    private int partOrderId, requestId, quantity;
    private String partName, status;
    private LocalDate orderDate;

    public PartOrder(int partOrderId, int requestId, String partName,
                     int quantity, String status, LocalDate orderDate) {
        this.partOrderId = partOrderId;
        this.requestId = requestId;
        this.partName = partName;
        this.quantity = quantity;
        this.status = status;
        this.orderDate = orderDate;
    }

    public int getPartOrderId() {
        return partOrderId;
    }

    public void setPartOrderId(int partOrderId) {
        this.partOrderId = partOrderId;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    @Override
    public String toString() {
        return "PartOrder{" +
                "partOrderId=" + partOrderId +
                ", requestId=" + requestId +
                ", partName='" + partName + '\'' +
                ", quantity=" + quantity +
                ", status='" + status + '\'' +
                ", orderDate=" + orderDate +
                '}';
    }
}
