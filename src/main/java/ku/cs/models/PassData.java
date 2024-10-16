package ku.cs.models;

import java.util.UUID;

public class PassData {
    UUID userUuid;
    Object data;

    public PassData(UUID userUuid) {
        this.userUuid = userUuid;
        this.data = null;
    }

    public PassData(UUID userUuid, Object data) {
        this.userUuid = userUuid;
        this.data = data;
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
}
