package zhc.go.tz.hrpayroll.enums;

public enum ApprovalRejectionEnum {
    APPROVAL("APPROVAL"),
    REJECTION("REJECTION");

    private String approvalStatus;

    ApprovalRejectionEnum(String approvalStatus){
        this.setApprovalStatus(approvalStatus);
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }
}
