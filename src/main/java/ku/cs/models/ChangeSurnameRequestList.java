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
        status = status.trim();
        type = type.trim();
        oldSurnameThai = oldSurnameThai.trim();
        newSurnameThai = newSurnameThai.trim();
        oldSurnameEng = oldSurnameEng.trim();
        newSurnameEng = newSurnameEng.trim();
        if(!status.isEmpty() && !type.isEmpty() && !oldSurnameThai.isEmpty() && !newSurnameThai.isEmpty() && !oldSurnameEng.isEmpty() && !newSurnameEng.isEmpty()) {
            changeSurnameRequests.add(new ChangeSurnameRequest(date, status, type, uuid, studentUuid, approverUuid, rejectionReason, oldSurnameThai, newSurnameThai, oldSurnameEng, newSurnameEng));
        }
    }

    public ArrayList<ChangeSurnameRequest> getChangeSurnameRequests() {
        return changeSurnameRequests;
    }
}
