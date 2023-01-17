package zhc.go.tz.hrpayroll.enums;

public enum BillStatusEnum {
    PAID("PAID"),
    UNPAID("UNPAID"),
    AWAITING_CANCELATION("AWAITING_CANCELATION"),
    CANCELED("CANCELED");

    private String billStatus;

    BillStatusEnum(String billStatus){
        this.setBillStatus(billStatus);
    }

	public String getBillStatus() {
		return billStatus;
	}

	public void setBillStatus(String billStatus) {
		this.billStatus = billStatus;
	}
}
