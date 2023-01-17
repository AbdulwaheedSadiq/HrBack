package zhc.go.tz.hrpayroll.enums;

public enum ZoneEnum {
    UNGUJA("UNGUJA"),
    PEMBA("PEMBA");

    private String zone;

    ZoneEnum(String zone){
        this.setZone(zone);
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }
}
