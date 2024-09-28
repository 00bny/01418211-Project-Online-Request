package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class ReplaceCertificateRequest extends Request{
    private String reason;

    public ReplaceCertificateRequest(LocalDateTime date, String status, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String reason) {
        super(date, status, type, uuid, studentUuid, approverUuid);
        this.reason = reason;
    }

    public String getReason() {
        return reason;
    }

}
