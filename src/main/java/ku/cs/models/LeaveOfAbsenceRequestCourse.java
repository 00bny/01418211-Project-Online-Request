package ku.cs.models;

public class LeaveOfAbsenceRequestCourse {
    private String courseCode;
    private String lecturer;

    public LeaveOfAbsenceRequestCourse(String courseCode, String lecturer) {
        this.courseCode = courseCode;
        this.lecturer = lecturer;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getLecturer() {
        return lecturer;
    }
}
