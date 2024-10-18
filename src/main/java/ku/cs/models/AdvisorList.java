package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class AdvisorList {
    private ArrayList<Advisor> advisors;

    public AdvisorList() {
        advisors = new ArrayList<>();
    }

    public void addNewAdvisor(String username, String password, String name, String date, String status, String profile, String role, UUID uuid, String id, UUID facultyUuid, UUID departmentUuid, String email) {
        username = username.trim();
        password = password.trim();
        name = name.trim();
        status = status.trim();
        profile = profile.trim();
        role = role.trim();
        id = id.trim();
        email = email.trim();
        if(!username.isEmpty() && !password.isEmpty() && !name.isEmpty() && !status.isEmpty() && !profile.isEmpty() && !role.isEmpty() && !id.isEmpty() && !email.isEmpty()) {
            Advisor exist = findAdvisorByUuid(uuid);
            if(exist == null) {
                advisors.add(new Advisor(username, password, name, date, status, profile, role, uuid, id, facultyUuid, departmentUuid, email));
            }
        }

    }

    public void addNewAdvisorObject(Advisor advisor) {
        if(!advisors.contains(advisor) && advisor != null) {
            advisors.add(advisor);
        }
    }

    public Advisor findAdvisorByUuid(UUID uuid) {
        for (Advisor advisor : advisors) {
            if (advisor.isUuid(uuid)) {
                return advisor;
            }
        }
        return null;
    }

    public int countAdvisorByFaculty(UUID uuid) {
        int count = 0;
        for (Advisor advisor : advisors) {
            if (advisor.getFacultyUuid().equals(uuid)) {
                count += 1;
            }
        }
        return count;
    }

    public int countAdvisorByDepartment(UUID uuid) {
        int count = 0;
        for (Advisor advisor : advisors) {
            if (advisor.getDepartmentUuid().equals(uuid)) {
                count += 1;
            }
        }
        return count;
    }

    public ArrayList<Advisor> getAdvisors() {
        return advisors;
    }
}
