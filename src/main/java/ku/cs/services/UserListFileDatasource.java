package ku.cs.services;

import ku.cs.models.Request;
import ku.cs.models.User;
import ku.cs.models.UserList;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.UUID;

public class UserListFileDatasource implements Datasource<UserList> {
    private String mainDirectory;
    private String subDirectory;

    public UserListFileDatasource(String mainDirectory, String subDirectory) {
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
    public UserList readData() {
        UserList users = new UserList();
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

                    // Parse user data
                    String username = data[0].trim();
                    String password = data[1].trim();
                    String name = data[2].trim();
                    LocalDateTime date = LocalDateTime.parse(data[3].trim());
                    String status = data[4].trim();
                    String profile = data[5].trim();
                    String role = data[6].trim();
                    UUID uuid = UUID.fromString(data[7].trim());

                    // Add the user to the list
                    users.addUser(username, password, name, date, status, profile, role, uuid);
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

        return users;
    }

    @Override
    public void writeData(UserList data) {
        File directory = new File(mainDirectory, subDirectory);
        File[] files = directory.listFiles((dir, name) -> name.endsWith(".csv"));

        if (files == null || files.length == 0) {
            throw new RuntimeException("No CSV files found in the directory: " + directory.getPath());
        }

        for (File file : files) {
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
                for (User user: data.getUsers()) {
                    String line = user.getUsername() + "," + user.getPassword() + "," + user.getName() + "," + user.getDate() + "," + user.getStatus() + "," + user.getProfile() + "," + user.getRole() + "," + user.getUuid();
                    buffer.append(line);
                    buffer.append("\n");
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            } finally {
                try {
                    buffer.flush();
                    buffer.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
