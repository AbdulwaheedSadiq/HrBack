package zhc.go.tz.hrpayroll.enums;

public enum PropertyStatusEnum {
    FREE("FREE"),
    OCCUPIED("OCCUPIED");

    private String propertyStatus;

    PropertyStatusEnum(String propertyStatus){
        this.setPropertyStatus(propertyStatus);
    }

    public String getPropertyStatus() {
        return propertyStatus;
    }

    public void setPropertyStatus(String propertyStatus) {
        this.propertyStatus = propertyStatus;
    }
}
