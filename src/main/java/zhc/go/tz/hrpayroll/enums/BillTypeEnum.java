package zhc.go.tz.hrpayroll.enums;

public enum BillTypeEnum {
    MONTHLY("MONTHLY"),
    CONTRACT("CONTRACT"),
    BOND("BOND"),
    BALANCE("BALANCE"),
    OUTSTANDING("OUTSTANDING"),
    CONTRACT_DELAY("CONTRACT_DELAY"),

    OTHER_BILLS("OTHER_BILLS");

    private String billType;

    BillTypeEnum(String billType){
        this.setBillType(billType);
    }

	public String getBillType() {
		return billType;
	}

	public void setBillType(String billType) {
		this.billType = billType;
	}
}
