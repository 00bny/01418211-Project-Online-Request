package ku.cs.models;

import java.time.LocalDateTime;
import java.util.UUID;

public class Request {
    private LocalDateTime date;
    private String status;
    private String id;
    private String type;
    private UUID uuid;
    private UUID studentUuid;
    private Student student;
    private UUID approverUuid;
    private Approver approver;


//    public Request(String date, String time, String id, String senderName, String senderFaculty, String senderDepartment, String type) {
//        this.date = date;
//        this.time = time;
//        this.id = id;
//        this.senderName = senderName;
//        this.senderFaculty = senderFaculty;
//        this.senderDepartment = senderDepartment;
//        this.type = type;
//        status = "รออนุมัติ";
//    }

//    public Request(String date, String time, String id, String senderName, String senderFaculty, String senderDepartment, String type,  String status) {
//        this.date = date;
//        this.time = time;
//        this.id = id;
//        this.senderName = senderName;
//        this.senderFaculty = senderFaculty;
//        this.senderDepartment = senderDepartment;
//        this.type = type;
//        this.status = status;
//    }
//
//    public Request(String id, String type, String senderName, String senderFaculty, String senderDepartment) {
//        this.id = id;
//        this.type = type;
//        this.senderName = senderName;
//        this.senderFaculty = senderFaculty;
//        this.senderDepartment = senderDepartment;
//    }

    public Request(LocalDateTime date, String status, String id, String type, UUID uuid, UUID studentUuid, UUID approverUuid) {
        this.date = date;
        this.status = status;
        this.id = id;
        this.type = type;
        this.uuid = uuid;
        this.studentUuid = studentUuid;
        this.approverUuid = approverUuid;
    }

//    public boolean isId(String id) {
//        return this.id.equals(id);
//    }

    public boolean isUuid(UUID uuid) {
        return this.uuid.equals(uuid);
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getId() {
        return id;
    }

    public String getType() {return type;}

    public String getStatus() {
        return status;
    }

    public UUID getUuid() {
        return uuid;
    }

    public UUID getStudentUuid() {
        return studentUuid;
    }

    public Student getStudent() {
        return student;
    }

    public UUID getApproverUuid() {
        return approverUuid;
    }

    public Approver getApprover() {
        return approver;
    }

    //    public String getDate() { return date; }
//    public String getTime() { return time; }
//    public String getId() { return id; }
//    public String getSenderName() { return senderName; }
//    public String getSenderFaculty() { return senderFaculty; }
//    public String getSenderDepartment() { return senderDepartment; }
//    public String getType() { return type; }
//    public String getStatus() { return status; }

}