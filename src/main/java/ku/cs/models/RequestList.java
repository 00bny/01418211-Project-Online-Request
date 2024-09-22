package ku.cs.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class RequestList {
    private static ArrayList<Request> requests;

    public RequestList() {
        requests = new ArrayList<>();
    }


//    public void addNewRequest(String date, String time, String id, String senderName, String senderFaculty, String senderDepartment, String type, String status) {
//        date = date.trim();
//        time = time.trim();
//        id = id.trim();
//        senderName = senderName.trim();
//        senderFaculty = senderFaculty.trim();
//        senderDepartment = senderDepartment.trim();
//        type = type.trim();
//        status = status.trim();
//
//        if (!date.equals("") && !time.equals("") && !id.equals("") && !senderName.equals("") && !senderFaculty.equals("") && !senderDepartment.equals("") && !type.equals("") && !status.equals("")) {
//            Request exist = findRequestById(id);
//            if (exist == null) {
//                requests.add(new Request(date, time, id, senderName, senderFaculty, senderDepartment, type, status));
//            }
//        }
//    }

    public void addNewRequest(LocalDateTime date, String status, String id, String type, UUID uuid, UUID studentUuid, UUID approverUuid) {
        id = id.trim();
        status = status.trim();
        if (!id.isEmpty() && !status.isEmpty()) {
            Request exist = findRequestByUuid(uuid);
            if (exist == null) {
                requests.add(new Request(date, status, id, type, uuid, studentUuid, approverUuid));
            }
        }
    }

//    public Request findRequestById(String id) {
//        for (Request request : requests) {
//            if (request.isId(id)) {
//                return request;
//            }
//        }
//        return null;
//    }

    public Request findRequestByUuid(UUID uuid) {
        for (Request request : requests) {
            if (request.isUuid(uuid)) {
                return request;
            }
        }
        return null;
    }


    public static ArrayList<Request> getRequests() {
        return requests;
    }

//    public void printRequests() {
//        for (Request request : requests) {
//            System.out.println(request);
//        }
//    }


}
