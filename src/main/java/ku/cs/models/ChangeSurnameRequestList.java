package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class ChangeSurnameRequestList {
    private ArrayList<ChangeSurnameRequest> changeSurnameRequests;

    public ChangeSurnameRequestList() {
        changeSurnameRequests = new ArrayList<>();
    }

    public void addNewChangeSurnameRequestList(LocalDateTime date, String status, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String oldSurnameThai, String newSurnameThai, String oldSurnameEng, String newSurnameEng) {
        changeSurnameRequests.add(new ChangeSurnameRequest(date, status, type, uuid, studentUuid, approverUuid, rejectionReason, oldSurnameThai, newSurnameThai, oldSurnameEng, newSurnameEng));
    }

    public void removeChangeSurnameRequestListByUuid(UUID uuid) {
        changeSurnameRequests.removeIf(changeSurnameRequest -> changeSurnameRequest.getUuid().equals(uuid));
    }

    public ArrayList<ChangeSurnameRequest> getChangeSurnameRequests() {
        return changeSurnameRequests;
    }
}
