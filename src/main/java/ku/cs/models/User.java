package ku.cs.models;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class User {
    private String name;
    private String username;
    private String password;
    private String role;


    public User(String name, String username, String role) {
        this.name = name;
        this.username = username;
        this.role = role;
        password = null;
    }

    public User(String name, String username, String role, String password) {
        this(name, username, role);
        setPassword(password);
    }

    public boolean isUsername(String username) {
        return this.username.equals(username);
    }

    public void setPassword(String password) {
        this.password = BCrypt.withDefaults().hashToString(12, password.toCharArray());
    }

    public boolean validatePassword(String password) {
        BCrypt.Result result = BCrypt.verifyer().verify(password.toCharArray(), this.password);
        return result.verified;
    }

    public String getName() { return name; }

    public String getUsername() { return username; }

    public String getPassword() { return password; }

    public String getRole() { return role; }
}