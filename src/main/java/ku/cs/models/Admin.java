package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class Admin extends User{
    public Admin(String username, String password, String name, LocalDateTime date, String status, String profile, String role, UUID uuid) {
        super(username, password, name, date, status, profile, role, uuid);
    }
}
