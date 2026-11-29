package main.carcompanymanagementsystem.FairujMahmud_2431412;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class User implements Serializable {

    protected int id, nid;
    protected String name, address, gender, bg, pw, nationality;
    protected LocalDate dob, doj;

    public User(int id, int nid, String name, String address, String gender,
                String bg, String pw, String nationality, LocalDate dob, LocalDate doj) {
        this.id = id;
        this.nid = nid;
        this.name = name;
        this.address = address;
        this.gender = gender;
        this.bg = bg;
        this.pw = pw;
        this.nationality = nationality;
        this.dob = dob;
        this.doj = doj;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNid() {
        return nid;
    }

    public void setNid(int nid) {
        this.nid = nid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBg() {
        return bg;
    }

    public void setBg(String bg) {
        this.bg = bg;
    }

    public String getPw() {
        return pw;
    }

    public void setPw(String pw) {
        this.pw = pw;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public LocalDate getDoj() {
        return doj;
    }

    public void setDoj(LocalDate doj) {
        this.doj = doj;
    }

    public abstract void makeComplain();

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", nid=" + nid +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", gender='" + gender + '\'' +
                ", bg='" + bg + '\'' +
                ", pw='" + pw + '\'' +
                ", nationality='" + nationality + '\'' +
                ", dob=" + dob +
                ", doj=" + doj +
                '}';
    }
}
