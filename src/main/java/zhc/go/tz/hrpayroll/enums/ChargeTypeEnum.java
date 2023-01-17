package zhc.go.tz.hrpayroll.enums;

public enum ChargeTypeEnum {
    FINE("FINE"),
    OTHER_CHARGES("OTHER_CHARGES");

    private String chargeType;

    ChargeTypeEnum(String chargeType){
        this.setChargeType(chargeType);
    }

	public String getChargeType() {
		return chargeType;
	}

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}
}
