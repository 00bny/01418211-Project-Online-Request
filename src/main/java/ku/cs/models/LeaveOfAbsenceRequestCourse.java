package ku.cs.models;

public class LeaveOfAbsenceRequestCourse {
    private String courseCode;
    private String lecturer;

    public LeaveOfAbsenceRequestCourse(String courseCode, String lecturer) {
        this.courseCode = courseCode;
        this.lecturer = lecturer;
    }

    public boolean isCourseCode(String courseCode) {
        return this.courseCode.equals(courseCode);
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getLecturer() {
        return lecturer;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setLecturer(String lecturer) {
        this.lecturer = lecturer;
    }
}
