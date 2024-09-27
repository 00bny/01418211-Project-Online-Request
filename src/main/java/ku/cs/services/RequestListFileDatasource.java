package ku.cs.services;

import ku.cs.models.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.UUID;

public class RequestListFileDatasource implements Datasource<RequestList> {
    private String mainDirectory;
    private String subDirectory;

    public RequestListFileDatasource(String mainDirectory, String subDirectory) {
        this.mainDirectory = mainDirectory;
        this.subDirectory = subDirectory;
        checkDirectoryIsExisted();
    }

    private void checkDirectoryIsExisted() {
        File directory = new File(mainDirectory, subDirectory);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    @Override
    public RequestList readData() {
        RequestList requests = new RequestList();
        File directory = new File(mainDirectory, subDirectory);

        // List all files in the directory
        File[] files = directory.listFiles((dir, name) -> name.endsWith(".csv"));

        if (files == null || files.length == 0) {
            throw new RuntimeException("No CSV files found in the directory: " + directory.getPath());
        }

        for (File file : files) {
            FileInputStream fileInputStream = null;
            try {
                // Prepare the FileInputStream
                fileInputStream = new FileInputStream(file);
                InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                BufferedReader buffer = new BufferedReader(inputStreamReader);

                String line;
                while ((line = buffer.readLine()) != null) {
                    if (line.trim().isEmpty()) continue; // Skip empty lines

                    // Split the line by commas
                    String[] data = line.split(",");

                    LocalDateTime date = LocalDateTime.parse(data[0].trim());
                    String status = data[1].trim();
                    String type = data[2].trim();
                    UUID uuid = UUID.fromString(data[3].trim());
                    UUID studentUuid = UUID.fromString(data[4].trim());
                    UUID approverUuid = UUID.fromString(data[5].trim());

                    // Add the user to the list
                    Request r = new Request(date, status, type, uuid, studentUuid, approverUuid);
                    requests.addNewRequest(date, status, type, uuid, studentUuid, approverUuid);
                }
            } catch (FileNotFoundException e) {
                throw new RuntimeException("File not found: " + file.getName(), e);
            } catch (IOException e) {
                throw new RuntimeException("Error reading file: " + file.getName(), e);
            } finally {
                // Ensure the FileInputStream is closed in the finally block
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e) {
                        // Handle the error while closing the stream
                        e.printStackTrace();
                    }
                }
            }
        }

        return requests;
    }


//    @Override
//    public void writeData(RequestList data) {
//        String filePath = mainDirectoryName + File.separator + subDirectoryName + File.separator + fileName;
//        File file = new File(filePath);
//
//        // เตรียม object ที่ใช้ในการเขียนไฟล์
//        FileOutputStream fileOutputStream = null;
//
//        try {
//            fileOutputStream = new FileOutputStream(file);
//        } catch (FileNotFoundException e) {
//            throw new RuntimeException(e);
//        }
//
//        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(
//                fileOutputStream,
//                StandardCharsets.UTF_8
//        );
//        BufferedWriter buffer = new BufferedWriter(outputStreamWriter);
//
//        try {
//            // สร้าง csv ของ Student และเขียนลงในไฟล์ทีละบรรทัด
//            for (Request request : data.getRequests()) {
////                String line = request.getDate() + "," + request.getTime() + "," + request.getId() + "," + request.getSenderName() + "," + request.getSenderFaculty() + "," + request.getSenderDepartment() + "," + request.getType() + "," + request.getStatus();
//                String line = request.getDate() + "," + request.getStatus() + "," + request.getId() + "," + request.getType() + "," + request.getUuid() + "," + request.getStudentUuid() + "," + request.getApproverUuid();
//                buffer.append(line);
//                buffer.append("\n");
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        } finally {
//            try {
//                buffer.flush();
//                buffer.close();
//            }
//            catch (IOException e){
//                throw new RuntimeException(e);
//            }
//        }
//    }

    @Override
    public void writeData(RequestList data) {
//        File directory = new File(mainDirectory, subDirectory);
//        File[] files = directory.listFiles((dir, name) -> name.endsWith(".csv"));
//
//        if (files == null || files.length == 0) {
//            throw new RuntimeException("No CSV files found in the directory: " + directory.getPath());
//        }
//
//        for (File file : files) {
//            // เตรียม object ที่ใช้ในการเขียนไฟล์
//            FileOutputStream fileOutputStream = null;
//
//            try {
//                fileOutputStream = new FileOutputStream(file);
//            } catch (FileNotFoundException e) {
//                throw new RuntimeException(e);
//            }
//
//            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(
//                    fileOutputStream,
//                    StandardCharsets.UTF_8
//            );
//            BufferedWriter buffer = new BufferedWriter(outputStreamWriter);
//
//            try {
//                // สร้าง csv ของ Student และเขียนลงในไฟล์ทีละบรรทัด
//                for (Request request : data.getRequests()) {
//                    String line = request.getDate() + "," + request.getStatus() + "," + request.getType() + "," + request.getUuid() + "," + request.getStudentUuid() + "," + request.getApproverUuid();
//                    buffer.append(line);
//                    buffer.append("\n");
//                }
//            } catch (IOException e) {
//                throw new RuntimeException(e);
//            } finally {
//                try {
//                    buffer.flush();
//                    buffer.close();
//                } catch (IOException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        }
    }
}
