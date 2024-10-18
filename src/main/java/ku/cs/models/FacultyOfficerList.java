package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class FacultyOfficerList {
    private ArrayList<FacultyOfficer> facultyOfficers;

    public FacultyOfficerList() {
        facultyOfficers = new ArrayList<>();
    }

    public void addFacultyOfficer(String username, String password, String name, String date, String status, String profile, String role, UUID uuid, UUID facultyUuid, String email) {
        username = username.trim();
        password = password.trim();
        name = name.trim();
        status = status.trim();
        profile = profile.trim();
        role = role.trim();
        email = email.trim();
        if(!username.isEmpty() && !password.isEmpty() && !name.isEmpty() && !status.isEmpty() && !profile.isEmpty() && !role.isEmpty() && !email.isEmpty()) {
            FacultyOfficer exist = findFacultyOfficerByUuid(uuid);
            if(exist == null) {
                facultyOfficers.add(new FacultyOfficer(username, password, name, date, status, profile, role, uuid, facultyUuid, email));
            }
        }

    }

    public void addNewFacultyOfficerObject(FacultyOfficer facultyOfficer) {
        if(!facultyOfficers.contains(facultyOfficer) && facultyOfficer != null) {
            facultyOfficers.add(facultyOfficer);
        }
    }

    public FacultyOfficer findFacultyOfficerByUuid(UUID uuid) {
        for (FacultyOfficer facultyOfficer : facultyOfficers) {
            if (facultyOfficer.isUuid(uuid)) {
                return facultyOfficer;
            }
        }
        return null;
    }

    public int countFacultyOfficerByFaculty(UUID uuid) {
        int count = 0;
        for (FacultyOfficer facultyOfficer : facultyOfficers) {
            if (facultyOfficer.getFacultyUuid().equals(uuid)) {
                count += 1;
            }
        }
        return count;
    }

    public ArrayList<FacultyOfficer> getFacultyOfficers() {
        return facultyOfficers;
    }
}
