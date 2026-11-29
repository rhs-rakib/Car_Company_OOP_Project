package main.carcompanymanagementsystem.FairujMahmud_2431412.MaintenanceTechnician;

import main.carcompanymanagementsystem.FairujMahmud_2431412.User;

import java.time.LocalDate;

public class MaintenanceTechnician extends User {

    public MaintenanceTechnician(int id, int nid, String name, String address,
                                 String gender, String bg, String pw,
                                 String nationality, LocalDate dob, LocalDate doj) {
        super(id, nid, name, address, gender, bg, pw, nationality, dob, doj);
    }



    @Override
    public void makeComplain() {
    }

    @Override
    public String toString() {
        return "MaintenanceTechnician{}";
    }
}

