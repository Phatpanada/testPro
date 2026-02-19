package model;

public class User {
    private String username;
    private String role; // owner / customer

    public User(String username, String role) {
        this.username = username;
        this.role = role;
    }

    public String getRole() { return role; }
}
