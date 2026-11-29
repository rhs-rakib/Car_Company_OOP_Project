
package main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser;

import java.time.LocalDate;

public class PaintSprayer extends Machine {

    public PaintSprayer(String machineId, LocalDate lastMaintenanceDate) {
        super(machineId, "OK", lastMaintenanceDate);
    }

    @Override
    public int getMaintenanceIntervalDays() {
        return 14;
    }

    @Override
    public String getMachineType() {
        return "Paint Sprayer";
    }

    @Override
    public String runDiagnostics() {
        return "Nozzle pressure and paint flow checked. Result: OK";
    }
}