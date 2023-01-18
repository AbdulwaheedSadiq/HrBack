package zhc.go.tz.hrpayroll.dto.bank_details;

import lombok.Data;

@Data
public class BankDetailsRequestDto {
    private Long employeeId;
    private Long bankId;
    private String accountNumber;
    private Long CreatedBy;
}
