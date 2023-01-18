package zhc.go.tz.hrpayroll.dto.deduction;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.AllowanceTypeEnum;

@Data
public class DeductionRequestDto {
    private Long id;
    private String deductionName;
    private AllowanceTypeEnum type;
    private Double amount;
    private Long createdBy;
}
