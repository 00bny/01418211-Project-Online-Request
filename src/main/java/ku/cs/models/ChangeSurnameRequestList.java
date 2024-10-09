package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class ChangeSurnameRequestList {
    private ArrayList<ChangeSurnameRequest> changeSurnameRequests;

    public ChangeSurnameRequestList() {
        changeSurnameRequests = new ArrayList<>();
    }

    public void addNewChangeSurnameRequestList(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String oldSurnameThai, String newSurnameThai, String oldSurnameEng, String newSurnameEng) {
        changeSurnameRequests.add(new ChangeSurnameRequest(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason, oldSurnameThai, newSurnameThai, oldSurnameEng, newSurnameEng));
    }

    public void removeChangeSurnameRequestListByUuid(UUID uuid) {
        changeSurnameRequests.removeIf(changeSurnameRequest -> changeSurnameRequest.getUuid().equals(uuid));
    }

    public ArrayList<ChangeSurnameRequest> getChangeSurnameRequests() {
        return changeSurnameRequests;
    }
}
