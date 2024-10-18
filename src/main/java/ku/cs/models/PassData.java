package ku.cs.models;

import java.util.UUID;

public class PassData {
    UUID userUuid;
    Object data;
    Object secondData;

    public PassData(UUID userUuid) {
        this.userUuid = userUuid;
        this.data = null;
        this.secondData = null;
    }

    public PassData(UUID userUuid, Object data) {
        this.userUuid = userUuid;
        this.data = data;
        this.secondData = null;
    }

    public PassData(UUID userUuid, Object data, Object secondData) {
        this.userUuid = userUuid;
        this.data = data;
        this.secondData = secondData;
    }

    public UUID getUserUuid() {
        return userUuid;
    }

    public void setUserUuid(UUID userUuid) {
        this.userUuid = userUuid;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public Object getSecondData() {
        return secondData;
    }

    public void setSecondData(Object secondData) {
        this.secondData = secondData;
    }
}
