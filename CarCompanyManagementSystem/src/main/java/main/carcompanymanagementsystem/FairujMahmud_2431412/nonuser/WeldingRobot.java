package main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser;

import java.time.LocalDate;

public class WeldingRobot extends Machine {

    public WeldingRobot(String machineId, LocalDate lastMaintenanceDate) {
        super(machineId, "OK", lastMaintenanceDate);
    }

    @Override
    public int getMaintenanceIntervalDays() {
        return 30;
    }

    @Override
    public String getMachineType() {
        return "Welding Robot";
    }

    @Override
    public String runDiagnostics() {
        return "Welding arm calibration and wire feed checked. Result: OK";
    }
}
