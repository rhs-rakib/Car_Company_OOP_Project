package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import java.io.Serializable;

public class Customer extends User implements Serializable {
    public Customer(String name, int id, String password) {
        super(name, id, password);
    }
}
