package main.carcompanymanagementsystem.FairujMahmud_2431412;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class User implements Serializable {

    public User(int id, int nid, String name, String address, String gender, String bg, String pw, String nationality, LocalDate dob, LocalDate doj) {
    }

    public abstract void makeComplain();
}
