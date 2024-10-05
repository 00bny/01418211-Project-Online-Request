package ku.cs.services;

import ku.cs.models.Approver;
import ku.cs.models.ApproverList;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class ApproverListFileDatasource implements Datasource<ApproverList> {
    private String mainDirectoryName;
    private String subDirectoryName;
    private String fileName;

    public ApproverListFileDatasource(String mainDirectoryName, String subDirectoryName, String fileName) {
        this.mainDirectoryName = mainDirectoryName;
        this.subDirectoryName = subDirectoryName;
        this.fileName = fileName;
        checkFileIsExisted();
    }

    // ตรวจสอบว่ามีไฟล์ให้อ่านหรือไม่ ถ้าไม่มีให้สร้างไฟล์เปล่า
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
    public ApproverList readData() {
        ApproverList approvers = new ApproverList();
        String filePath = mainDirectoryName + File.separator + subDirectoryName + File.separator + fileName;
        File file = new File(filePath);

        // เตรียม object ที่ใช้ในการอ่านไฟล์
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
            // ใช้ while loop เพื่ออ่านข้อมูลรอบละบรรทัด
            while ( (line = buffer.readLine()) != null ){
                // ถ้าเป็นบรรทัดว่าง ให้ข้าม
                if (line.equals("")) continue;

                // แยกสตริงด้วย ,
                String[] data = line.split(",");

                UUID approverUuid = UUID.fromString(data[0]);
                String name = data[1].trim();
                String position = data[2].trim();
                UUID facultyUuid = UUID.fromString(data[3].trim());
                if (data.length == 4)
                    approvers.addNewApprover(approverUuid, name, position, facultyUuid);
                else if (data.length == 5) {
                    UUID departmentUuid = UUID.fromString(data[4].trim());
                    approvers.addNewApprover(approverUuid, name, position, facultyUuid, departmentUuid);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return approvers;
    }

    @Override
    public void writeData(ApproverList data) {
        String filePath = mainDirectoryName + File.separator + subDirectoryName + File.separator + fileName;
        File file = new File(filePath);

        // เตรียม object ที่ใช้ในการเขียนไฟล์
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
            // สร้าง csv ของ Student และเขียนลงในไฟล์ทีละบรรทัด
            for (Approver approver : data.getApprovers()) {
                if (approver.getDepartmentUuid() == null) {
                    String line = approver.getApproverUuid() + "," + approver.getName() + "," + approver.getPosition() + "," + approver.getFacultyUuid();
                    buffer.append(line);
                } else if (approver.getDepartmentUuid() != null) {
                    String line = approver.getApproverUuid() + "," + approver.getName() + "," + approver.getPosition() + "," + approver.getFacultyUuid() + "," + approver.getDepartmentUuid();
                    buffer.append(line);
                }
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
