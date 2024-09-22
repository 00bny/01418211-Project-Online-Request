package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class OtherRequest extends Request {
    private String request;

    public OtherRequest(LocalDateTime date, String status, String id, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String request) {
        super(date, status, id, type, uuid, studentUuid, approverUuid);
        this.request = request;
    }
}
