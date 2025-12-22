package users;

public class User {
    private String username;
    private Role role;

    public User(String username, Role role) {
        this.username = username;
        this.role = role;
    }

    public String getUsername() { return username; }
    public Role getRole() { return role; }
    public String getName() {
        return username;
    }

    @Override
    public String toString() {
        return username + " [" + role + "]";
    }
}
