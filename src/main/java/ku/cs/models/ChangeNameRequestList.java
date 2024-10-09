package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class ChangeNameRequestList {
    private ArrayList<ChangeNameRequest> changeNameRequests;

    public ChangeNameRequestList() {
        changeNameRequests = new ArrayList<>();
    }

    public void addNewChangeNameRequestList(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String oldNameThai, String newNameThai, String oldNameEng, String newNameEng) {
        changeNameRequests.add(new ChangeNameRequest(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason, oldNameThai, newNameThai, oldNameEng, newNameEng));
    }

    public void removeChangeNameRequestListByUuid(UUID uuid) {
        changeNameRequests.removeIf(changeNameRequest -> changeNameRequest.getUuid().equals(uuid));
    }

    public ArrayList<ChangeNameRequest> getChangeNameRequests() {
        return changeNameRequests;
    }
}
