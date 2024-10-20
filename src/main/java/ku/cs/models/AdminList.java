package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class AdminList {
    private ArrayList<Admin> admins;

    public AdminList() {
        admins = new ArrayList<>();
    }

    public void addNewAdmin(String username, String password, String name, String date, String status, String profile, String role, UUID uuid) {
        username = username.trim();
        password = password.trim();
        name = name.trim();
        status = status.trim();
        profile = profile.trim();
        role = role.trim();
        if (!username.isEmpty() && !password.isEmpty() && !name.isEmpty() && !status.isEmpty() && !profile.isEmpty() && !role.isEmpty()) {
            Admin exist = findAdminByUuid(uuid);
            if (exist == null) {
                admins.add(new Admin(username, password, name, date, status, profile, role, uuid));
            }
        }
    }

    public void addNewAdminObject(Admin admin) {
        if(!admins.contains(admin) && admin != null) {
            admins.add(admin);
        }
    }

    public Admin findAdminByUuid(UUID uuid) {
        for (Admin admin : admins) {
            if (admin.isUuid(uuid)) {
                return admin;
            }
        }
        return null;
    }

    public ArrayList<Admin> getAdmins() {
        return admins;
    }
}
