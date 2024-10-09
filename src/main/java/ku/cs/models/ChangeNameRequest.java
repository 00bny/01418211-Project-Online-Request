package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class ChangeNameRequest extends Request{
    private String oldNameThai;
    private String newNameThai;
    private String oldNameEng;
    private String newNameEng;

    public ChangeNameRequest(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String oldNameThai, String newNameThai, String oldNameEng, String newNameEng) {
        super(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason);
        this.oldNameThai = oldNameThai;
        this.newNameThai = newNameThai;
        this.oldNameEng = oldNameEng;
        this.newNameEng = newNameEng;
    }

    public String getOldNameThai() {
        return oldNameThai;
    }

    public String getNewNameThai() {
        return newNameThai;
    }

    public String getOldNameEng() {
        return oldNameEng;
    }

    public String getNewNameEng() {
        return newNameEng;
    }

    @Override
    public String toString() {
        return getDate() + "," + getStatus() + "," + getSecondStatus() + "," + getType() + "," + getUuid() + "," + getStudentUuid() + "," + getApproverUuid() + "," + getRejectionReason() + "," + oldNameThai + "," + newNameThai + "," + oldNameEng + "," + newNameEng;
    }
}
