package zhc.go.tz.hrpayroll.dto.allowance;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.AllowanceTypeEnum;

@Data
public class AllowanceRequestDto {
    private String allowanceName;
    private AllowanceTypeEnum type;
    private Double amount;
    private Long createdBy;
}
