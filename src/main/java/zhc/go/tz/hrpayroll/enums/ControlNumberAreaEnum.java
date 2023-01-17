package zhc.go.tz.hrpayroll.enums;

public enum ControlNumberAreaEnum {
    BILL("BILL"),
    OTHER_BILLS("OTHER_BILLS"),

    PRIVATE_BILLS("PRIVATE_BILLS");

    private String controlNumberArea;
    ControlNumberAreaEnum(String controlNumberArea){
        this.setControlNumberArea(controlNumberArea);
    }
    public String getControlNumberArea() {
        return controlNumberArea;
    }
    public void setControlNumberArea(String controlNumberArea) {
        this.controlNumberArea = controlNumberArea;
    }
}
