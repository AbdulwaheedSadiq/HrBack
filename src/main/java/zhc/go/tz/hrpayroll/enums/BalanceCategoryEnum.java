package zhc.go.tz.hrpayroll.enums;

public enum BalanceCategoryEnum {
    INCREMENT("INCREMENT"),
    DECREMENT("DECREMENT");

    private String balanceCategory;

    BalanceCategoryEnum(String balanceCategory){
        this.setBalanceCategory(balanceCategory);
    }

    public String getBalanceCategory() {
        return balanceCategory;
    }

    public void setBalanceCategory(String balanceCategory) {
        this.balanceCategory = balanceCategory;
    }
}
