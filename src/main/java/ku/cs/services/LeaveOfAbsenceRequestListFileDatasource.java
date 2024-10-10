package ku.cs.services;

import ku.cs.models.LeaveOfAbsenceRequest;
import ku.cs.models.LeaveOfAbsenceRequestList;
import ku.cs.models.ResignRequest;
import ku.cs.models.ResignRequestList;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class LeaveOfAbsenceRequestListFileDatasource implements Datasource<LeaveOfAbsenceRequestList>{
    private String mainDirectoryName;
    private String subDirectoryName;
    private String fileName;

    public LeaveOfAbsenceRequestListFileDatasource(String mainDirectoryName, String subDirectoryName, String fileName) {
        this.mainDirectoryName = mainDirectoryName;
        this.subDirectoryName = subDirectoryName;
        this.fileName = fileName;
        checkFileIsExisted();
    }

    private void checkFileIsExisted() {
        File file = new File(mainDirectoryName, subDirectoryName);
        if (!file.exists()) {
            file.mkdirs();
        }
        String filePath = mainDirectoryName + File.separator + subDirectoryName + File.separator + fileName;
        file = new File(filePath);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public LeaveOfAbsenceRequestList readData() {
        LeaveOfAbsenceRequestList leaveOfAbsenceRequests = new LeaveOfAbsenceRequestList();
        String filePath = mainDirectoryName + File.separator + subDirectoryName + File.separator + fileName;
        File file = new File(filePath);

        FileInputStream fileInputStream = null;

        try {
            fileInputStream = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        InputStreamReader inputStreamReader = new InputStreamReader(
                fileInputStream,
                StandardCharsets.UTF_8
        );
        BufferedReader buffer = new BufferedReader(inputStreamReader);

        String line = "";
        try {
            while ( (line = buffer.readLine()) != null ){
                if (line.equals("")) continue;

                String[] data = line.split(",");

                String date = data[0].trim();
                String status = data[1].trim();
                String secondStatus = data[2].trim();
                String type = data[3].trim();
                UUID uuid = UUID.fromString(data[4].trim());
                UUID studentUuid = UUID.fromString(data[5].trim());
                UUID approverUuid = UUID.fromString(data[6].trim());
                String rejectionReason = data[7].trim();
                String reason = data[8].trim();
                String numSemester = data[9].trim();
                String fromSemester = data[10].trim();
                String fromYear = data[11].trim();
                String toSemester = data[12].trim();
                String toYear = data[13].trim();
                String presentSemester = data[14].trim();
                String presentYear = data[15].trim();

                HashMap<String, String> course = new HashMap<>();
                int i = 16;

                while (i < data.length) {
                    if (i + 1 < data.length) {
                        String id = data[i].trim();
                        String advisor = data[i + 1].trim();
                        course.put(id, advisor);
                    }
                    i += 2;
                }

                leaveOfAbsenceRequests.addNewLeaveOfAbsenceRequest(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason, reason, numSemester, fromSemester, fromYear, toSemester, toYear, presentSemester, presentYear, course);

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return leaveOfAbsenceRequests;
    }

    @Override
    public void writeData(LeaveOfAbsenceRequestList data) {
        String filePath = mainDirectoryName + File.separator + subDirectoryName + File.separator + fileName;
        File file = new File(filePath);

        FileOutputStream fileOutputStream = null;

        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(
                fileOutputStream,
                StandardCharsets.UTF_8
        );
        BufferedWriter buffer = new BufferedWriter(outputStreamWriter);

        try {
            for (LeaveOfAbsenceRequest leaveOfAbsenceRequest : data.getLeaveOfAbsenceRequests()) {
                String line = leaveOfAbsenceRequest.getDate() + "," + leaveOfAbsenceRequest.getStatus() + "," + leaveOfAbsenceRequest.getSecondStatus() + "," + leaveOfAbsenceRequest.getType() + "," + leaveOfAbsenceRequest.getUuid() + "," + leaveOfAbsenceRequest.getStudentUuid() + "," + leaveOfAbsenceRequest.getApproverUuid() + "," + leaveOfAbsenceRequest.getRejectionReason() + "," + leaveOfAbsenceRequest.getReason() + "," + leaveOfAbsenceRequest.getNumSemester() + "," + leaveOfAbsenceRequest.getFromSemester()  + "," + leaveOfAbsenceRequest.getFromYear() + "," + leaveOfAbsenceRequest.getToSemester() + "," + leaveOfAbsenceRequest.getToYear() + "," + leaveOfAbsenceRequest.getPresentSemester() + "," + leaveOfAbsenceRequest.getPresentYear();
                String course = "";
                for (Map.Entry<String, String> entry : leaveOfAbsenceRequest.getCourse().entrySet()) {
                    String id = entry.getKey();
                    String advisor = entry.getValue();
                    course = course + "," + id + "," + advisor;
                }
                line = line + course;
                buffer.append(line);
                buffer.append("\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                buffer.flush();
                buffer.close();
            }
            catch (IOException e){
                throw new RuntimeException(e);
            }
        }

    }

}
