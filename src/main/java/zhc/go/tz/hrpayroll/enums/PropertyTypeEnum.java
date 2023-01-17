package zhc.go.tz.hrpayroll.enums;

public enum PropertyTypeEnum {
    COMMERCIAL("COMMERCIAL"),
    RESIDENTIAL("RESIDENTIAL"),
    PRIVATE("PRIVATE");

    private String propertyType;

    PropertyTypeEnum(String propertyType){
        this.setPropertyType(propertyType);
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }
}
