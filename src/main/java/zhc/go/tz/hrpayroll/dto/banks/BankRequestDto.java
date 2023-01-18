package zhc.go.tz.hrpayroll.dto.banks;

import lombok.Data;

@Data
public class BankRequestDto {
    private String bankName;
    private String shortName;
    private Long createdBy;
}
