package main.carcompanymanagementsystem.FairujMahmud_2431412;

import java.io.Serializable;
import java.time.LocalDate;

public class MaintenanceRequest implements Serializable {

    private int requestId;
    private String machineId, description, severity, status;
    private LocalDate dateLogged;

    public MaintenanceRequest(int requestId, String machineId, String description,
                              String severity, String status, LocalDate dateLogged) {
        this.requestId = requestId;
        this.machineId = machineId;
        this.description = description;
        this.severity = severity;
        this.status = status;
        this.dateLogged = dateLogged;
    }

    public LocalDate getDateLogged() {
        return dateLogged;
    }

    public void setDateLogged(LocalDate dateLogged) {
        this.dateLogged = dateLogged;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMachineId() {
        return machineId;
    }

    public void setMachineId(String machineId) {
        this.machineId = machineId;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    @Override
    public String toString() {
        return "MaintenanceRequest{" +
                "requestId=" + requestId +
                ", machineId='" + machineId + '\'' +
                ", description='" + description + '\'' +
                ", severity='" + severity + '\'' +
                ", status='" + status + '\'' +
                ", dateLogged=" + dateLogged +
                '}';
    }
}
