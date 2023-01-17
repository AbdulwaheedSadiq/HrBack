package zhc.go.tz.hrpayroll.enums;

public enum ApprovalStatusEnum {
    APPROVED("APPROVED"),
    NOT_APPROVED("NOT_APPROVED"),
    REJECTED("REJECTED");

    private String approvalStatus;

    ApprovalStatusEnum(String approvalStatus){
        this.setApprovalStatus(approvalStatus);
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }
}
