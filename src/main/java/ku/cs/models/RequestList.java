package ku.cs.models;

import ku.cs.services.*;

import java.time.LocalDateTime;
import java.util.*;

public class RequestList {
    private ArrayList<Request> requests;

    private ResignRequestList resignRequestList;
    private OtherRequestList otherRequestList;
    private ReplaceCertificateRequestList replaceCertificateRequestList;
    private ChangeNameRequestList changeNameRequestList;
    private ChangeSurnameRequestList changeSurnameRequestList;
    private LeaveOfAbsenceRequestList leaveOfAbsenceRequestList;

    private ResignRequestListDatasource resignRequestListDatasource;
    private OtherRequestListFileDatasource otherRequestListFileDatasource;
    private ReplaceCertificateRequestListFileDatasource replaceCertificateRequestListFileDatasource;
    private ChangeNameRequestListFileDatasource changeNameRequestListFileDatasource;
    private ChangeSurnameRequestListFileDatasource changeSurnameRequestListFileDatasource;
    private LeaveOfAbsenceRequestListFileDatasource leaveOfAbsenceRequestListFileDatasource;

    public RequestList() {
        requests = new ArrayList<>();
    }

    public ArrayList<Request> readRequest() {
        resignRequestListDatasource = new ResignRequestListDatasource("data","request","resignation-request.csv");
        otherRequestListFileDatasource = new OtherRequestListFileDatasource("data","request","other-request.csv");
        replaceCertificateRequestListFileDatasource = new ReplaceCertificateRequestListFileDatasource("data","request","replace-certificate-request.csv");
        changeNameRequestListFileDatasource = new ChangeNameRequestListFileDatasource("data","request","change-name-request.csv");
        changeSurnameRequestListFileDatasource = new ChangeSurnameRequestListFileDatasource("data","request","change-surname-request.csv");
        leaveOfAbsenceRequestListFileDatasource = new LeaveOfAbsenceRequestListFileDatasource("data","request","leave-of-absence-request.csv");

        resignRequestList = resignRequestListDatasource.readData();
        otherRequestList = otherRequestListFileDatasource.readData();
        replaceCertificateRequestList = replaceCertificateRequestListFileDatasource.readData();
        changeNameRequestList = changeNameRequestListFileDatasource.readData();
        changeSurnameRequestList = changeSurnameRequestListFileDatasource.readData();
        leaveOfAbsenceRequestList = leaveOfAbsenceRequestListFileDatasource.readData();

        requests.addAll(resignRequestList.getResignRequests());
        requests.addAll(otherRequestList.getOtherRequests());
        requests.addAll(replaceCertificateRequestList.getReplaceCertificateRequests());
        requests.addAll(changeNameRequestList.getChangeNameRequests());
        requests.addAll(changeSurnameRequestList.getChangeSurnameRequests());
        requests.addAll(leaveOfAbsenceRequestList.getLeaveOfAbsenceRequests());

        return requests;
    }

    public void addNewRequest(String date, String status, String secondStatus, String type, UUID uuid, UUID studentUuid, UUID approverUuid, String rejectionReason) {
        Request exist = findRequestByUuid(uuid);
        if(exist == null){
            requests.add(new Request(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason));
        }
    }

    public Request findRequestByUuid(UUID uuid) {
        for (Request request : requests) {
            if (request.isUuid(uuid)) {
                return request;
            }
        }
        return null;
    }

    public Request findLatestRequestByUuid(UUID uuid) {
        for (Request request : requests) {
            if (request.isUuid(uuid) && request.getUuid().equals(uuid) && request.getDate().equals(getRequestLatestDate(request.getUuid()).getDate())) {
                return request;
            }
        }
        return null;
    }

    public int countAllRequest() {
        int count = 0;
        for (Request request : requests) {
            if (request.getDate().equals(getRequestLatestDate(request.getUuid()).getDate())) {
                count += 1;
            }
        }
        return count;
    }

    public int countApproveRequest() {
        int count = 0;
        for (Request request : requests) {
            if (request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน") &&
                    request.getDate().equals(getRequestLatestDate(request.getUuid()).getDate())) {
                count += 1;
            }
        }
        return count;
    }

    public int countApproveRequestByFaculty(UUID faculty, StudentList studentList) {
        int count = 0;
        for (Request request : requests) {
            Student student = studentList.findStudentByUuid(request.getStudentUuid());
            if (request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน") &&
                    student.getFacultyUuid().equals(faculty) &&
                    request.getDate().equals(getRequestLatestDate(request.getUuid()).getDate())) {
                count += 1;
            }
        }
        return count;
    }

    public int countApproveRequestByDepartment(UUID department, StudentList studentList) {
        int count = 0;
        for (Request request : requests) {
            Student student = studentList.findStudentByUuid(request.getStudentUuid());
            if (request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน") &&
                    student.getDepartmentUuid().equals(department) &&
                    request.getDate().equals(getRequestLatestDate(request.getUuid()).getDate())) {
                count += 1;
            }
        }
        return count;
    }


    public int countInProgressRequest() {
        int count = 0;
        for (Request request : requests) {
            if (!request.getSecondStatus().equals("คำร้องดำเนินการครบถ้วน") &&
                    !request.getSecondStatus().equals("คำร้องถูกปฏิเสธ") &&
                    request.getDate().equals(getRequestLatestDate(request.getUuid()).getDate())) {
                count += 1;
            }
        }
        return count;
    }

    public int countRejectRequest() {
        int count = 0;
        for (Request request : requests) {
            if (request.getSecondStatus().equals("คำร้องถูกปฏิเสธ") &&
                    request.getDate().equals(getRequestLatestDate(request.getUuid()).getDate())) {
                count += 1;
            }
        }
        return count;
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

    public ArrayList<Request> getRequests() {
        return requests;
    }

    @Override
    public String toString() {
        return "RequestList{" +
                "requests=" + requests +
                '}';
    }
}
