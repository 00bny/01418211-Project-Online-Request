package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class ResignRequest extends Request {
    private String reason;

    public ResignRequest(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String reason) {
        super(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason);
        this.reason = reason;
    }

    public String getReason() {
        return reason;
    }
}
