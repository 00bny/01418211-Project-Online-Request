package ku.cs.services;

import ku.cs.models.DepartmentOfficer;
import ku.cs.models.DepartmentOfficerList;
import ku.cs.models.Student;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.UUID;

public class DepartmentOfficerListFileDatasource implements Datasource<DepartmentOfficerList> {
    private String mainDirectoryName;
    private String subDirectoryName;
    private String fileName;

    public DepartmentOfficerListFileDatasource(String mainDirectoryName, String subDirectoryName, String fileName) {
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
    public DepartmentOfficerList readData() {
        DepartmentOfficerList departmentOfficers = new DepartmentOfficerList();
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

                String username = data[0].trim();
                String password = data[1].trim();
                String name = data[2].trim();
                String date = data[3].trim();
                String status = data[4].trim();
                String profile = data[5].trim();
                String role = data[6].trim();
                UUID uuid = UUID.fromString(data[7].trim());
                UUID facultyUuid = UUID.fromString(data[8].trim());
                UUID departmentUuid = UUID.fromString(data[9].trim());
                String email = data[10].trim();

                departmentOfficers.addDepartmentOfficer(username, password, name, date, status, profile, role, uuid, facultyUuid, departmentUuid, email);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return departmentOfficers;
    }

    @Override
    public void writeData(DepartmentOfficerList data) {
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
            for (DepartmentOfficer departmentOfficer : data.getDepartmentOfficers()) {
                String line = departmentOfficer.getUsername() + "," + departmentOfficer.getPassword() + "," + departmentOfficer.getName() + "," + departmentOfficer.getDate() + "," + departmentOfficer.getStatus() + "," + departmentOfficer.getProfile() + "," + departmentOfficer.getRole()  + "," + departmentOfficer.getUuid() + "," + departmentOfficer.getFacultyUuid() + "," + departmentOfficer.getDepartmentUuid() + "," + departmentOfficer.getEmail();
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
