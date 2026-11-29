package main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser;

import java.io.Serializable;
import java.time.LocalDate;

public class VehicleBuild implements Serializable {

    private int buildId, orderId;
    private String vehicleType, lineId, currentStage;
    private LocalDate dateAssigned;

    public VehicleBuild(int buildId, int orderId, String vehicleType,
                        String lineId, String currentStage, LocalDate dateAssigned) {
        this.buildId = buildId;
        this.orderId = orderId;
        this.vehicleType = vehicleType;
        this.lineId = lineId;
        this.currentStage = currentStage;
        this.dateAssigned = dateAssigned;
    }

    public int getBuildId() {
        return buildId;
    }

    public void setBuildId(int buildId) {
        this.buildId = buildId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getLineId() {
        return lineId;
    }

    public void setLineId(String lineId) {
        this.lineId = lineId;
    }

    public String getCurrentStage() {
        return currentStage;
    }

    public void setCurrentStage(String currentStage) {
        this.currentStage = currentStage;
    }

    public LocalDate getDateAssigned() {
        return dateAssigned;
    }

    public void setDateAssigned(LocalDate dateAssigned) {
        this.dateAssigned = dateAssigned;
    }

    @Override
    public String toString() {
        return "VehicleBuild{" +
                "buildId=" + buildId +
                ", orderId=" + orderId +
                ", vehicleType='" + vehicleType + '\'' +
                ", lineId='" + lineId + '\'' +
                ", currentStage='" + currentStage + '\'' +
                ", dateAssigned=" + dateAssigned +
                '}';
    }
}
