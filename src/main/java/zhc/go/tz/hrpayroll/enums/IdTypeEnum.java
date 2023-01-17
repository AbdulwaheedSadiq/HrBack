package zhc.go.tz.hrpayroll.enums;

public enum IdTypeEnum {
    ZANZIBARI_ID("ZANZIBAR_ID"),
    NATIONAL_ID("NATIONAL_ID"),
    PASSPORT("PASSPORT");

    private String idType;

    IdTypeEnum(String idType){
        this.setIdType(idType);
    }

	public String getIdType() {
		return idType;
	}

	public void setIdType(String idType) {
		this.idType = idType;
	}
}
