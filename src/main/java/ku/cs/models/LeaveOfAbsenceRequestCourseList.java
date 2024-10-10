package ku.cs.models;

import java.util.ArrayList;
import java.util.UUID;

public class LeaveOfAbsenceRequestCourseList {
    private ArrayList<LeaveOfAbsenceRequestCourse> leaveOfAbsenceRequestCourses;

    public LeaveOfAbsenceRequestCourseList() {
        leaveOfAbsenceRequestCourses = new ArrayList<>();
    }

    public void addNewLeaveOfAbsenceRequestCourse(String courseCode, String lecturer) {
        leaveOfAbsenceRequestCourses.add(new LeaveOfAbsenceRequestCourse(courseCode, lecturer));
    }

    public ArrayList<LeaveOfAbsenceRequestCourse> getLeaveOfAbsenceRequestCourses() {
        return leaveOfAbsenceRequestCourses;
    }
}