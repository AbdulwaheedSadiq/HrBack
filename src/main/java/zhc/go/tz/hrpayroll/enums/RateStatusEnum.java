package zhc.go.tz.hrpayroll.enums;

public enum RateStatusEnum {
    INACTIVE("INACTIVE"),
    ACTIVE("ACTIVE");

    private String rateStatus;


    RateStatusEnum(String rateStatus){
        this.setRateStatus(rateStatus);
    }


    public String getRateStatus() {
        return rateStatus;
    }


    public void setRateStatus(String rateStatus) {
        this.rateStatus = rateStatus;
    }
}
