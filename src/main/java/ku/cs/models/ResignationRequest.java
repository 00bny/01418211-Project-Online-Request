package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class ResignationRequest extends Request {
    private String reason;

    public ResignationRequest(LocalDateTime date, String status, String id, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String reason) {
        super(date, status, id, type, uuid, studentUuid, approverUuid);
        this.reason = reason;
    }
}
