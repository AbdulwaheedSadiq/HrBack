package zhc.go.tz.hrpayroll.enums;

public enum CurrencyEnum {
    TZS("TZS"),
    USD("USD");

    private String currency;

    CurrencyEnum(String currency){
        this.setCurrency(currency);
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
