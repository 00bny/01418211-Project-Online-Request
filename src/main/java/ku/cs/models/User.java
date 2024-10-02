package ku.cs.models;

import at.favre.lib.crypto.bcrypt.BCrypt;

import java.time.LocalDateTime;
import java.util.UUID;

public class User {
    private String username;
    private String password;
    private String name;
    private LocalDateTime date;
    private String status;
    private String profile;
    private String role;
    private UUID uuid;

//    public User(String name, String username, String role) {
//        this.name = name;
//        this.username = username;
//        this.role = role;
//        this.password = null;
//    }

//    public User(String name, String username, String password, String role) {
//        this(name, username, role);
//        this.password = password;
//    }


    public User(String username, String password, String name, LocalDateTime date, String status, String profile, String role, UUID uuid) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.date = date;
        this.status = status;
        this.profile = profile;
        this.role = role;
        this.uuid = uuid;
    }

    public void setUuid() {
        this.uuid =  UUID.randomUUID();;
    }

    public boolean isUuid(UUID uuid) {
        return this.uuid.equals(uuid);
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

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    public String getProfile() {
        return profile;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getRole() { return role; }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }
}