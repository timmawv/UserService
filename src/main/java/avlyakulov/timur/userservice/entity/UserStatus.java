package avlyakulov.timur.userservice.entity;

public enum UserStatus {

    GROUP("group"),
    ORDER("order"),
    CLOSED("closed"),
    OPEN("open");

    private final String status;

    UserStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
