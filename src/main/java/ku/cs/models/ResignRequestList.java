package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class ResignRequestList {
    private ArrayList<ResignRequest> resignRequests;

    public ResignRequestList() {
        resignRequests = new ArrayList<>();
    }

    public void addNewResignRequestList(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String reason) {
        resignRequests.add(new ResignRequest(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason, reason));
    }

    public void removeResignRequestListByUuid(UUID uuid) {
        resignRequests.removeIf(resignRequest -> resignRequest.getUuid().equals(uuid));
    }

    public ArrayList<ResignRequest> getResignRequests() {
        return resignRequests;
    }
}
