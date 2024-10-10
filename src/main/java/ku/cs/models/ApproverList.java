package ku.cs.models;

import java.util.ArrayList;
import java.util.UUID;

public class ApproverList {
    private ArrayList<Approver> approvers;

    public ApproverList() {
        approvers = new ArrayList<>();
    }

    // for faculty approver
    public void addNewApprover(UUID approverUuid, String name, String position, UUID facultyUuid) {
        name = name.trim();
        position = position.trim();
        if (!name.isEmpty() && !position.isEmpty()) {
            Approver newApprover = new Approver(approverUuid ,name, position, facultyUuid);
            Approver exist = findApproverByObject(newApprover);
            if (exist == null) {
                approvers.add(newApprover);
            }
        }
    }

    // for department approver
    public void addNewApprover(UUID approverUuid, String name, String position, UUID facultyUuid, UUID departmentUuid) {
        name = name.trim();
        position = position.trim();
        if (!name.isEmpty() && !position.isEmpty()) {
            Approver newApprover = new Approver(approverUuid ,name, position, facultyUuid, departmentUuid);
            Approver exist = findApproverByObject(newApprover);
            if (exist == null) {
                approvers.add(newApprover);
            }
        }
    }

    public Approver findApproverByObject(Approver approver) {
        for (Approver existingApprover : approvers) {
            if (existingApprover.equals(approver)) {
                return existingApprover;
            }
        }
        return null;
    }

    public UUID findApproverUuidByName(String name) {
        for (Approver existingApprover : approvers) {
            if (existingApprover.getName().equals(name)) {
                return existingApprover.getApproverUuid();
            }
        }
        return null;
    }

    public ArrayList<Approver> getApprovers() {
        return approvers;
    }
}
