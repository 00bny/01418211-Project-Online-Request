package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class ReplaceCertificateRequestList {
    private ArrayList<ReplaceCertificateRequest> replaceCertificateRequests;

    public ReplaceCertificateRequestList() {
        replaceCertificateRequests = new ArrayList<>();
    }

    public void addNewReplaceCertificateRequestList(LocalDateTime date, String status, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String reason) {
        status = status.trim();
        type = type.trim();
        reason = reason.trim();
        if(!status.isEmpty() && !type.isEmpty() && !reason.isEmpty()) {
            replaceCertificateRequests.add(new ReplaceCertificateRequest(date, status, type, uuid, studentUuid, approverUuid, reason));
        }
    }

    public ArrayList<ReplaceCertificateRequest> getReplaceCertificateRequests() {
        return replaceCertificateRequests;
    }
}
