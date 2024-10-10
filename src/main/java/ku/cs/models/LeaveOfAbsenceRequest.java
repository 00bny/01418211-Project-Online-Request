package ku.cs.models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

public class LeaveOfAbsenceRequest extends Request{
    private String reason;
    private String numSemester;
    private String fromSemester;
    private String fromYear;
    private String toSemester;
    private String toYear;
    private String presentSemester;
    private String presentYear;
    private HashMap<String, String> course;

    public LeaveOfAbsenceRequest(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String reason, String numSemester, String fromSemester, String fromYear, String toSemester, String toYear, String presentSemester, String presentYear, HashMap<String, String> course) {
        super(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason);
        this.reason = reason;
        this.numSemester = numSemester;
        this.fromSemester = fromSemester;
        this.fromYear = fromYear;
        this.toSemester = toSemester;
        this.toYear = toYear;
        this.presentSemester = presentSemester;
        this.presentYear = presentYear;
        this.course = course;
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

    public HashMap<String, String> getCourse() {
        return course;
    }
}
