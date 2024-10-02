package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class OtherRequestList {
    private ArrayList<OtherRequest> otherRequests;

    public OtherRequestList() {
        otherRequests = new ArrayList<>();
    }

    public void addNewOtherRequestList(LocalDateTime date, String status, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String reason) {
        status = status.trim();
        type = type.trim();
        reason = reason.trim();
        if(!status.isEmpty() && !type.isEmpty() && !reason.isEmpty()) {
            otherRequests.add(new OtherRequest(date, status, type, uuid, studentUuid, approverUuid, rejectionReason, reason));
        }
    }

    public ArrayList<OtherRequest> getOtherRequests() {
        return otherRequests;
    }
}
