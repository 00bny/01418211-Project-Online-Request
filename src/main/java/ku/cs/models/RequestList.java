package ku.cs.models;

import java.time.LocalDateTime;
import java.util.*;

public class RequestList {
    private static ArrayList<Request> requests;

    public RequestList() {
        requests = new ArrayList<>();
    }

    public void addNewRequest(LocalDateTime date, String status, String type, UUID uuid, UUID studentUuid, UUID approverUuid) {
        status = status.trim();
        if (!status.isEmpty()) {
            requests.add(new Request(date, status, type, uuid, studentUuid, approverUuid));
        }
    }

//    public void filterRequestsByStudentUuid(UUID studentUuid) {
//        requests.removeIf(request -> !(request.getStudentUuid().equals(studentUuid)));
//    }
//
//    public void filterRequestsByRequestUuid(UUID requestUuid) {
//        requests.removeIf(request -> !(request.getUuid().equals(requestUuid)));
//    }
//
//    public void filterRequestsByFacultyUuid(UUID facultyUuid, StudentList studentList) {
//        requests.removeIf(request -> {
//            Student student = studentList.findStudentByUuid(request.getStudentUuid());
//            UUID requestFacultyUuid = student.getFacultyUuid();
//            return !requestFacultyUuid.equals(facultyUuid);
//        });
//    }
//
//    public void filterRequestsByDepartmentUuid(UUID departmentUuid, StudentList studentList) {
//        requests.removeIf(request -> {
//            Student student = studentList.findStudentByUuid(request.getStudentUuid());
//            UUID requestDepartmentUuid = student.getDepartmentUuid();
//            return !requestDepartmentUuid.equals(departmentUuid);
//        });
//    }
//
//    public void filterToLatestDate() {
//        requests.removeIf(request -> {
//            LocalDateTime requestDate = request.getDate();
//            LocalDateTime latestDateForUuid = getRequestLatestDate(request.getUuid()).getDate();
//            return !requestDate.equals(latestDateForUuid);
//        });
//    }

    public Request findRequestByUuid(UUID uuid) {
        for (Request request : requests) {
            if (request.isUuid(uuid)) {
                return request;
            }
        }
        return null;
    }

    public void sort(Comparator<Request> comparator) {
        Collections.sort(requests, comparator);
    }

    public Request getRequestLatestDate(UUID requestUuid) {
        if(findRequestByUuid(requestUuid) == null){
            throw new IllegalStateException("No requests found");
        }
        Request maxRequest = findRequestByUuid(requestUuid);
        for(Request request : requests){
            if(request.compareTo(maxRequest) > 0 && requestUuid.equals(request.getUuid())){
                maxRequest = request;
            }
        }
        return maxRequest;
    }

    public static ArrayList<Request> getRequests() {
        return requests;
    }

}
