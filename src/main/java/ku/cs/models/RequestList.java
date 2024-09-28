package ku.cs.models;

import ku.cs.services.ApproverListFileDatasource;
import ku.cs.services.OtherRequestListFileDatasource;
import ku.cs.services.ResignRequestListDatasource;
import ku.cs.services.StudentListFileDatasource;

import java.time.LocalDateTime;
import java.util.*;

public class RequestList {
    private ArrayList<Request> requests;

    private ResignRequestList resignRequestList;
    private OtherRequestList otherRequestList;

    private ResignRequestListDatasource resignRequestListDatasource;
    private OtherRequestListFileDatasource otherRequestListFileDatasource;

    public RequestList() {
        requests = new ArrayList<>();
    }

    public ArrayList<Request> readRequest() {
        resignRequestListDatasource = new ResignRequestListDatasource("data","request","resignation-request.csv");
        resignRequestList = resignRequestListDatasource.readData();
        requests.addAll(resignRequestList.getResignRequests());

        otherRequestListFileDatasource = new OtherRequestListFileDatasource("data","request","other-request.csv");
        otherRequestList = otherRequestListFileDatasource.readData();
        requests.addAll(otherRequestList.getOtherRequests());

        return requests;
    }


    public void addNewRequest(LocalDateTime date, String status, String type, UUID uuid, UUID studentUuid, UUID approverUuid) {
        status = status.trim();
        type = type.trim();
        if (!status.isEmpty() && !type.isEmpty()) {
            Request exist = findRequestByUuid(uuid);
            if(exist == null){
                requests.add(new Request(date, status, type, uuid, studentUuid, approverUuid));
            }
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
