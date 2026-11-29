package main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Machine implements Serializable {

    protected String machineId, status;
    protected LocalDate lastMaintenanceDate;

    public Machine(String machineId, String status, LocalDate lastMaintenanceDate) {
        this.machineId = machineId;
        this.status = status;
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    public String getMachineId() {
        return machineId;
    }

    public void setMachineId(String machineId) {
        this.machineId = machineId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }

    public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    public int getDaysSinceMaintenance() {
        return (int) (LocalDate.now().toEpochDay() - lastMaintenanceDate.toEpochDay());
    }

    public String getMaintenanceFlag() {
        int days = getDaysSinceMaintenance();
        int interval = getMaintenanceIntervalDays();
        if (days >= interval) {
            return "Due";
        }
        else if (days >= interval - 3) {
            return "Due Soon";
        }
        else {
            return "OK";
        }
    }

    public abstract int getMaintenanceIntervalDays();

    public abstract String getMachineType();

    public abstract String runDiagnostics();

    @Override
    public String toString() {
        return "Machine{" +
                "machineId='" + machineId + '\'' +
                ", status='" + status + '\'' +
                ", lastMaintenanceDate=" + lastMaintenanceDate +
                '}';
    }
}
