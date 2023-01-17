package zhc.go.tz.hrpayroll.enums;

public enum PropertyConditionEnum {
    DAMAGED("DAMAGED"),
    NORMAL("NORMAL"),
    MAINTENANCE("MAINTENANCE");

    private String propertyCondition;

    PropertyConditionEnum(String propertyCondition) {
        this.setPropertyCondition(propertyCondition);
    }

    public String getPropertyCondition() {
        return propertyCondition;
    }

    public void setPropertyCondition(String propertyCondition) {
        this.propertyCondition = propertyCondition;
    }

}
