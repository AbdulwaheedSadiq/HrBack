package zhc.go.tz.hrpayroll.enums;

public enum ControlNumberStatusEnum {

    PAID("PAID"), UNPAID("UNPAID"), VERIFIED("VERIFIED"), CANCELED("CANCELED");

    private String controlNumberStatus;

    ControlNumberStatusEnum(String controlNumberStatus) {
        this.setControlNumberStatus(controlNumberStatus);
    }

    public String getControlNumberStatus() {
        return controlNumberStatus;
    }

    public void setControlNumberStatus(String controlNumberStatus) {
        this.controlNumberStatus = controlNumberStatus;
    }
}
