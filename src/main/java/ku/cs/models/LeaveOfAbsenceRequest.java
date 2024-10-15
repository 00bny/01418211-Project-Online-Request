package ku.cs.models;

import java.util.*;

public class LeaveOfAbsenceRequest extends Request{
    private String reason;
    private String numSemester;
    private String fromSemester;
    private String fromYear;
    private String toSemester;
    private String toYear;
    private String presentSemester;
    private String presentYear;
    private LeaveOfAbsenceRequestCourseList courses;

    public LeaveOfAbsenceRequest(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String reason, String numSemester, String fromSemester, String fromYear, String toSemester, String toYear, String presentSemester, String presentYear, LeaveOfAbsenceRequestCourseList courses) {
        super(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason);
        this.reason = reason;
        this.numSemester = numSemester;
        this.fromSemester = fromSemester;
        this.fromYear = fromYear;
        this.toSemester = toSemester;
        this.toYear = toYear;
        this.presentSemester = presentSemester;
        this.presentYear = presentYear;
        this.courses = courses;
    }

    public String getReason() {
        return reason;
    }

    public String getNumSemester() {
        return numSemester;
    }

    public String getFromSemester() {
        return fromSemester;
    }

    public String getFromYear() {
        return fromYear;
    }

    public String getToSemester() {
        return toSemester;
    }

    public String getToYear() {
        return toYear;
    }

    public String getPresentSemester() {
        return presentSemester;
    }

    public String getPresentYear() {
        return presentYear;
    }

    public LeaveOfAbsenceRequestCourseList getCourses() {
        return courses;
    }
}
