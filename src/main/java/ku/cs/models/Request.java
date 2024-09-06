package ku.cs.models;

public class Request {
    private String date;
    private String time;
    private String id;
    private String senderName;
    private String senderFaculty;
    private String senderDepartment;
    private String type;
    private String status;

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

    public Request(String date, String time, String id, String senderName, String senderFaculty, String senderDepartment, String type,  String status) {
        this.date = date;
        this.time = time;
        this.id = id;
        this.senderName = senderName;
        this.senderFaculty = senderFaculty;
        this.senderDepartment = senderDepartment;
        this.type = type;
        this.status = status;
    }

    public Request(String id, String type, String senderName, String senderFaculty, String senderDepartment) {
        this.id = id;
        this.type = type;
        this.senderName = senderName;
        this.senderFaculty = senderFaculty;
        this.senderDepartment = senderDepartment;
    }

    public boolean isId(String id) {
        return this.id.equals(id);
    }

    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getId() { return id; }
    public String getSenderName() { return senderName; }
    public String getSenderFaculty() { return senderFaculty; }
    public String getSenderDepartment() { return senderDepartment; }
    public String getType() { return type; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return "Request{" +
                "date='" + date + '\'' +
                ", time='" + time + '\'' +
                ", id='" + id + '\'' +
                ", senderName='" + senderName + '\'' +
                ", senderFaculty='" + senderFaculty + '\'' +
                ", senderDepartment='" + senderDepartment + '\'' +
                ", type='" + type + '\'' +
                ", status='" + status + '\'' +
                '}';
    }




}