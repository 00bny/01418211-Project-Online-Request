package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class ChangeNameRequestList {
    private ArrayList<ChangeNameRequest> changeNameRequests;

    public ChangeNameRequestList() {
        changeNameRequests = new ArrayList<>();
    }

    public void addNewChangeNameRequestList(LocalDateTime date, String status, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String oldNameThai, String newNameThai, String oldNameEng, String newNameEng) {
        status = status.trim();
        type = type.trim();
        oldNameThai = oldNameThai.trim();
        newNameThai = newNameThai.trim();
        oldNameEng = oldNameEng.trim();
        newNameEng = newNameEng.trim();
        if(!status.isEmpty() && !type.isEmpty() && !oldNameThai.isEmpty() && !newNameThai.isEmpty() && !oldNameEng.isEmpty() && !newNameEng.isEmpty()) {
            changeNameRequests.add(new ChangeNameRequest(date, status, type, uuid, studentUuid, approverUuid, rejectionReason, oldNameThai, newNameThai, oldNameEng, newNameEng));
        }
    }

    public ArrayList<ChangeNameRequest> getChangeNameRequests() {
        return changeNameRequests;
    }
}
