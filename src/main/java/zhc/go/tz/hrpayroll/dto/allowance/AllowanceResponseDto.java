package zhc.go.tz.hrpayroll.dto.allowance;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.AllowanceTypeEnum;

@Data
public class AllowanceResponseDto {
    private  Long id;
    private String allowanceName;
    private AllowanceTypeEnum type;
    private Double amount;
}
