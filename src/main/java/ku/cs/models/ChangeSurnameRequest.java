package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class ChangeSurnameRequest extends Request {
    private String oldSurnameThai;
    private String newSurnameThai;
    private String oldSurnameEng;
    private String newSurnameEng;

    public ChangeSurnameRequest(LocalDateTime date, String status, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String oldSurnameThai, String newSurnameThai, String oldSurnameEng, String newSurnameEng) {
        super(date, status, type, uuid, studentUuid, approverUuid, rejectionReason);
        this.oldSurnameThai = oldSurnameThai;
        this.newSurnameThai = newSurnameThai;
        this.oldSurnameEng = oldSurnameEng;
        this.newSurnameEng = newSurnameEng;
    }

    public String getOldSurnameThai() {
        return oldSurnameThai;
    }

    public String getNewSurnameThai() {
        return newSurnameThai;
    }

    public String getOldSurnameEng() {
        return oldSurnameEng;
    }

    public String getNewSurnameEng() {
        return newSurnameEng;
    }

    @Override
    public String toString() {
        return getDate() + "," + getStatus() + "," + getType() + "," + getUuid() + "," + getStudentUuid() + "," + getApproverUuid() + "," + getRejectionReason() + "," + oldSurnameThai + "," + newSurnameThai + "," + oldSurnameEng + "," + newSurnameEng;
    }
}
