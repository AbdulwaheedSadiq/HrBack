package zhc.go.tz.hrpayroll.enums;

public enum UserZoneEnum {
    OVERALL("OVERALL"),
    UNGUJA("UNGUJA"),
    PEMBA("PEMBA");

    private String zone;

    UserZoneEnum(String zone){
        this.setZone(zone);
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }
}
