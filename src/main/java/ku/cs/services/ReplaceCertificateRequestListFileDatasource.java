package ku.cs.services;

import ku.cs.models.ReplaceCertificateRequest;
import ku.cs.models.ReplaceCertificateRequestList;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.UUID;

public class ReplaceCertificateRequestListFileDatasource implements Datasource<ReplaceCertificateRequestList> {
    private String mainDirectoryName;
    private String subDirectoryName;
    private String fileName;

    public ReplaceCertificateRequestListFileDatasource(String mainDirectoryName, String subDirectoryName, String fileName) {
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
    public ReplaceCertificateRequestList readData() {
        ReplaceCertificateRequestList replaceCertificateRequestList = new ReplaceCertificateRequestList();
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

                replaceCertificateRequestList.addNewReplaceCertificateRequestList(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason, reason);

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return replaceCertificateRequestList;
    }

    @Override
    public void writeData(ReplaceCertificateRequestList data) {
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
            for (ReplaceCertificateRequest replaceCertificateRequest : data.getReplaceCertificateRequests()) {
                String line = replaceCertificateRequest.getDate() + "," + replaceCertificateRequest.getStatus() + "," + replaceCertificateRequest.getSecondStatus() + "," + replaceCertificateRequest.getType() + "," + replaceCertificateRequest.getUuid() + "," + replaceCertificateRequest.getStudentUuid() + "," + replaceCertificateRequest.getApproverUuid() + "," +  replaceCertificateRequest.getRejectionReason() + "," + replaceCertificateRequest.getReason();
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
