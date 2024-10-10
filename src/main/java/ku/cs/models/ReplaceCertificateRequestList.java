package ku.cs.models;

import java.util.ArrayList;
import java.util.UUID;

public class ReplaceCertificateRequestList {
    private ArrayList<ReplaceCertificateRequest> replaceCertificateRequests;

    public ReplaceCertificateRequestList() {
        replaceCertificateRequests = new ArrayList<>();
    }

    public void addNewReplaceCertificateRequest(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason, String reason) {
        replaceCertificateRequests.add(new ReplaceCertificateRequest(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason, reason));
    }

    public ArrayList<ReplaceCertificateRequest> getReplaceCertificateRequests() {
        return replaceCertificateRequests;
    }
}
