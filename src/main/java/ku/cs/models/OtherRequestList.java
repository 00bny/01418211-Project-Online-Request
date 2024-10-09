package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class OtherRequestList {
    private ArrayList<OtherRequest> otherRequests;

    public OtherRequestList() {
        otherRequests = new ArrayList<>();
    }

    public void addNewOtherRequestList(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String reason) {
        otherRequests.add(new OtherRequest(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason, reason));

    }

    public void removeOtherRequestListByUuid(UUID uuid) {
        otherRequests.removeIf(otherRequest -> otherRequest.getUuid().equals(uuid));
    }

    public ArrayList<OtherRequest> getOtherRequests() {
        return otherRequests;
    }
}
