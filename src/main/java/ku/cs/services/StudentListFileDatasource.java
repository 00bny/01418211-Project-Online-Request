package ku.cs.services;

import ku.cs.models.Student;
import ku.cs.models.StudentList;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.UUID;

public class StudentListFileDatasource implements Datasource<StudentList> {
    private String mainDirectoryName;
    private String subDirectoryName;
    private String fileName;

    public StudentListFileDatasource(String mainDirectoryName, String subDirectoryName, String fileName) {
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
    public StudentList readData() {
        StudentList students = new StudentList();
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

//                // อ่านข้อมูลตาม index แล้วจัดการประเภทของข้อมูลให้เหมาะสม
//                String name = data[1].trim();
//                String id = data[2].trim();
//                String faculty = data[3].trim();
//                LocalDateTime department = data[4].trim();
//                String email = data[5].trim();
//                String advisorName = data[6].trim();
//
//                // เพิ่มข้อมูลลงใน list
//                students.addNewStudent(name, id, faculty, department, email, advisorName);

                String username = data[0].trim();
                String password = data[1].trim();
                String name = data[2].trim();
                LocalDateTime date = LocalDateTime.parse(data[3].trim());
                String status = data[4].trim();
                String profile = data[5].trim();
                String role = data[6].trim();
                UUID uuid = UUID.fromString(data[7].trim());
                String id = data[8].trim();
                UUID facultyUuid = UUID.fromString(data[9].trim());
                UUID departmentUuid = UUID.fromString(data[10].trim());
                String email = data[11].trim();
                UUID advisorUuid = UUID.fromString(data[12].trim());

                students.addNewStudent(username, password, name, date, status, profile, role, uuid, id, facultyUuid, departmentUuid, email, advisorUuid);

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return students;
    }

    @Override
    public void writeData(StudentList data) {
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
            for (Student student : data.getStudents()) {
//                String line = student.getId() + "," + student.getFaculty() + "," + student.getDepartment() + "," + student.getEmail() + "," + student.getAdvisorName();
                String line = student.getUsername() + "," + student.getPassword() + "," + student.getName() + "," + student.getDate() + "," + student.getStatus() + "," + student.getProfile() + "," + student.getRole()  + "," + student.getUuid() + "," + student.getId() + "," + student.getFacultyUuid() + "," + student.getDepartmentUuid() + "," + student.getEmail() + "," + student.getAdvisorUuid();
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
