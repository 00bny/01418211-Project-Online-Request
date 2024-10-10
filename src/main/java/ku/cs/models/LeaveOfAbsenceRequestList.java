package ku.cs.models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;

public class LeaveOfAbsenceRequestList {
    private ArrayList<LeaveOfAbsenceRequest> leaveOfAbsenceRequests;

    public LeaveOfAbsenceRequestList() {
        leaveOfAbsenceRequests = new ArrayList<>();
    }

    public void addNewLeaveOfAbsenceRequest(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String reason, String numSemester, String fromSemester, String fromYear, String toSemester, String toYear, String presentSemester, String presentYear, LinkedHashMap<String, String> courses) {
        leaveOfAbsenceRequests.add(new LeaveOfAbsenceRequest(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason, reason, numSemester, fromSemester, fromYear, toSemester, toYear, presentSemester, presentYear, courses));
    }

    public ArrayList<LeaveOfAbsenceRequest> getLeaveOfAbsenceRequests() {
        return leaveOfAbsenceRequests;
    }
}
