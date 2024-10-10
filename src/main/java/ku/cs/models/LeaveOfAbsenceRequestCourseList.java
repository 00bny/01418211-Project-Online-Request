package ku.cs.models;

import java.util.ArrayList;

public class LeaveOfAbsenceRequestCourseList {
    private ArrayList<LeaveOfAbsenceRequestCourse> leaveOfAbsenceRequestCourses;

    public LeaveOfAbsenceRequestCourseList() {
        leaveOfAbsenceRequestCourses = new ArrayList<>();
    }

    public void addNewLeaveOfAbsenceRequestCourse(String courseCode, String lecturer) {
        leaveOfAbsenceRequestCourses.add(new LeaveOfAbsenceRequestCourse(courseCode, lecturer));
    }

    public LeaveOfAbsenceRequestCourse findCourseByCourseCode(String courseCode) {
        for(LeaveOfAbsenceRequestCourse course: leaveOfAbsenceRequestCourses) {
            if(course.isCourseCode(courseCode)) {
                return course;
            }
        }
        return null;
    }

    public ArrayList<LeaveOfAbsenceRequestCourse> getLeaveOfAbsenceRequestCourses() {
        return leaveOfAbsenceRequestCourses;
    }
}