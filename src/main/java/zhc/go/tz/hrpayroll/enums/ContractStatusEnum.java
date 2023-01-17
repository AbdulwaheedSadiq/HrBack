package zhc.go.tz.hrpayroll.enums;

public enum ContractStatusEnum {
    ACTIVE("ACTIVE"),
    EXPIRED("EXPIRED"),
    TERMINATED("TERMINATED"),
    CANCELED("CANCELED"),
    AWAITING_CANCELATION("AWAITING_CANCELATION"),
    AWAITING_TERMINATION("AWAITING_TERMINATION");

    private String contractStatus;

    ContractStatusEnum(String contractStatus){
        this.setContractStatus(contractStatus);
    }

	public String getContractStatus() {
		return contractStatus;
	}

	public void setContractStatus(String contractStatus) {
		this.contractStatus = contractStatus;
	}
}
