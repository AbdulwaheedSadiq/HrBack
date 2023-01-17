package zhc.go.tz.hrpayroll.enums;

public enum BalanceTypeEnum {
    BALANCE("BALANCE"),
    OUTSTANDING("OUTSTANDING"),

    PRIVATE("PRIVATE");

    private String balanceType;

    BalanceTypeEnum(String balanceType){
        this.setBalanceType(balanceType);
    }

    public String getBalanceType() {
        return balanceType;
    }

    public void setBalanceType(String balanceType) {
        this.balanceType = balanceType;
    }

}
