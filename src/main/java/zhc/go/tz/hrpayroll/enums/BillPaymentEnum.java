package zhc.go.tz.hrpayroll.enums;

public enum BillPaymentEnum {
    SYSTEM_BALANCE("SYSTEM_BALANCE"),
    BANK("BANK"),

    ZANMALIPO("ZANMALIPO");

    private String billPaymentType;

    BillPaymentEnum(String billPaymentType){
        this.setBillPaymentType(billPaymentType);
    }

    public String getBillPaymentType() {
        return billPaymentType;
    }

    public void setBillPaymentType(String billPaymentType) {
        this.billPaymentType = billPaymentType;
    }
}
