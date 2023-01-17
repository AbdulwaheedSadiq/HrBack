package zhc.go.tz.hrpayroll.enums;

public enum ApprovalTypeEnum {
	PROPERTY("PROPERTY"), RENTAL("RENTAL"), CHARGES("CHARGES"), CONTRACT_TERMINATION("CONTRACT_TERMINATION"),
	CONTRACT_CANCELATION("CONTRACT_CANCELATION"), BILL_CANCELATION("BILL_CANCELATION"),PROPERTY_RATE("PROPERTY_RATE");

	private String approvalType;

	ApprovalTypeEnum(String approval) {
		this.setApprovalType(approval);
	}

	public String getApprovalType() {
		return approvalType;
	}

	public void setApprovalType(String approvalType) {
		this.approvalType = approvalType;
	}

}
