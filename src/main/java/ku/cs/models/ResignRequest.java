package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class ResignRequest extends Request {
    private String reason;

    public ResignRequest(LocalDateTime date, String status, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String reason) {
        super(date, status, type, uuid, studentUuid, approverUuid);
        this.reason = reason;
    }

    public String getReason() {
        return reason;
    }

    @Override
    public String toString() {
        return "ResignRequest{" +
                "reason='" + reason + '\'' +
                '}';
    }
}
