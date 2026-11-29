package main.carcompanymanagementsystem.FairujMahmud_2431412.nonuser;

import java.time.LocalDate;

public class ConveyorMotor extends Machine {

    public ConveyorMotor(String machineId, LocalDate lastMaintenanceDate) {
        super(machineId, "OK", lastMaintenanceDate);
    }

    @Override
    public int getMaintenanceIntervalDays() {
        return 60;
    }

    @Override
    public String getMachineType() {
        return "Conveyor Motor";
    }

    @Override
    public String runDiagnostics() {
        return "Belt tension and motor temperature checked. Result: OK";
    }
}
