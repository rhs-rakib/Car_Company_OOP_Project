package main.carcompanymanagementsystem.rakib_2530696_javaFiles;

import java.io.Serializable;

public abstract class User implements Serializable {
    protected final String name;
    protected final int id;
    protected String password;

    public User(String name, int id, String password) {
        this.name = name;
        this.id = id;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
