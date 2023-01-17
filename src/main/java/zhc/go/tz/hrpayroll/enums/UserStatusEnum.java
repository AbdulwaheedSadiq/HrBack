package zhc.go.tz.hrpayroll.enums;

public enum UserStatusEnum {
    SUSPENDED("SUSPENDED"),
    ACTIVE("ACTIVE"),
    INACTIVE("INACTIVE");

    private String UserStatus;

    UserStatusEnum(String UserStatus){
        this.setUserStatus(UserStatus);
    }

    public String getUserStatus() {
        return UserStatus;
    }

    public void setUserStatus(String userStatus) {
        this.UserStatus = userStatus;
    }
}
