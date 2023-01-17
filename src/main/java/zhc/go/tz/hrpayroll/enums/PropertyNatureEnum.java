package zhc.go.tz.hrpayroll.enums;

public enum PropertyNatureEnum {
    GIFTED("GIFTED"),
    SHORT_LEASE("SHORT_LEASE"),
    COMPENSATION("COMPENSATION"),
    LONG_LEASE("LONG_LEASE");

    private String propertyNature;

    PropertyNatureEnum(String propertyNature){
        this.setPropertyNature(propertyNature);
    }

    public String getPropertyNature() {
        return propertyNature;
    }

    public void setPropertyNature(String propertyNature) {
        this.propertyNature = propertyNature;
    }
}
