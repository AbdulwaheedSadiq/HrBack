package zhc.go.tz.hrpayroll.dto.employee_allowance;

import lombok.Data;
import zhc.go.tz.hrpayroll.dto.allowance.AllowanceResponseDto;

@Data
public class EmployeeAllowanceResponceDto {
    private Long employeeId;
    private AllowanceResponseDto allowance;
    private Double amount;
}
