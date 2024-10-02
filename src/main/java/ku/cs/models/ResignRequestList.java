package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class ResignRequestList {
    private ArrayList<ResignRequest> resignRequests;

    public ResignRequestList() {
        resignRequests = new ArrayList<>();
    }

    public void addNewResignRequestList(LocalDateTime date, String status, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String reason) {
        status = status.trim();
        type = type.trim();
        reason = reason.trim();
        if(!status.isEmpty() && !type.isEmpty() && !reason.isEmpty()) {
            resignRequests.add(new ResignRequest(date, status, type, uuid, studentUuid, approverUuid, rejectionReason, reason));
        }
    }

    public ArrayList<ResignRequest> getResignRequests() {
        return resignRequests;
    }
}
