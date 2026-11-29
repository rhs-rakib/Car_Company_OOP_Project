package main.carcompanymanagementsystem.model;

public class Permission {
    private String role;
    private String permissionLevel;

    public Permission(String role, String permissionLevel) {
        this.role = role;
        this.permissionLevel = permissionLevel;
    }

    public String getRole() {
        return role;
    }

    public String getPermissionLevel() {
        return permissionLevel;
    }

    public void setPermissionLevel(String permissionLevel) {
        this.permissionLevel = permissionLevel;
    }

    public String toFileString() {
        return role + "=" + permissionLevel;
    }
}
