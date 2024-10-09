package ku.cs.services;

import ku.cs.models.ChangeNameRequest;
import ku.cs.models.ChangeNameRequestList;
import ku.cs.models.ChangeSurnameRequest;
import ku.cs.models.ChangeSurnameRequestList;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.UUID;

public class ChangeSurnameRequestListFileDatasource implements Datasource<ChangeSurnameRequestList>{
    private String mainDirectoryName;
    private String subDirectoryName;
    private String fileName;

    public ChangeSurnameRequestListFileDatasource(String mainDirectoryName, String subDirectoryName, String fileName) {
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
    public ChangeSurnameRequestList readData() {
        ChangeSurnameRequestList changeSurnameRequestList = new ChangeSurnameRequestList();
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
                String oldSurnameThai = data[8].trim();
                String newSurnameThai = data[9].trim();
                String oldSurnameEng = data[10].trim();
                String newSurnameEng = data[11].trim();

                changeSurnameRequestList.addNewChangeSurnameRequestList(date, status, secondStatus, type, uuid, studentUuid, approverUuid, rejectionReason, oldSurnameThai, newSurnameThai, oldSurnameEng, newSurnameEng);

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return changeSurnameRequestList;
    }

    @Override
    public void writeData(ChangeSurnameRequestList data) {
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
            for (ChangeSurnameRequest changeSurnameRequest : data.getChangeSurnameRequests()) {
                String line = changeSurnameRequest.toString();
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
