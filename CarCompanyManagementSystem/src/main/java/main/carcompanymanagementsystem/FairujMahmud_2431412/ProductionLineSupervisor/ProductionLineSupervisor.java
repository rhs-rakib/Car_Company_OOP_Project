package main.carcompanymanagementsystem.FairujMahmud_2431412.ProductionLineSupervisor;

import main.carcompanymanagementsystem.FairujMahmud_2431412.User;

import java.time.LocalDate;

public class ProductionLineSupervisor extends User {

    public ProductionLineSupervisor(int id, int nid, String name, String address,
                                    String gender, String bg, String pw,
                                    String nationality, LocalDate dob, LocalDate doj) {
        super(id, nid, name, address, gender, bg, pw, nationality, dob, doj);
    }

    @Override
    public String toString() {
        return "ProductionLineSupervisor{}";
    }

    @Override
    public void makeComplain() {
    }
}