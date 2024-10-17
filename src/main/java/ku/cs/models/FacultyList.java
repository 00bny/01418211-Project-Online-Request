package ku.cs.models;

import java.util.ArrayList;
import java.util.UUID;

public class FacultyList {
    private ArrayList<Faculty> faculties;

    public FacultyList() {
        faculties = new ArrayList<>();
    }

    public void addNewFaculty(UUID facultyUuid, String facultyId, String facultyName) {
        facultyId = facultyId.trim();
        facultyName = facultyName.trim();
        if (!facultyId.isEmpty() && !facultyName.isEmpty()) {
            Faculty exist = findFacultyByUuid(facultyUuid);
            if (exist == null) {
                faculties.add(new Faculty(facultyUuid, facultyId, facultyName));
            }
        }
    }

    public Faculty findFacultyByUuid(UUID facultyUuid) {
        for (Faculty faculty : faculties) {
            if (faculty.isUuid(facultyUuid)) {
                return faculty;
            }
        }
        return null;
    }

    public Faculty findFacultyByName(String name) {
        for (Faculty faculty : faculties) {
            if (faculty.isFacultyName(name)) {
                return faculty;
            }
        }
        return null;
    }

    public ArrayList<Faculty> getFaculties() {
        return faculties;
    }
}
