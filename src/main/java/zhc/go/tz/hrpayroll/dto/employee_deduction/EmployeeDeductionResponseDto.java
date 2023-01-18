package zhc.go.tz.hrpayroll.dto.employee_deduction;

import lombok.Data;
import zhc.go.tz.hrpayroll.model.Deduction;

@Data
public class EmployeeDeductionResponseDto {
    private Long employeeId;
    private Deduction deduction;
    private Double amount;
    private Long createdBy;
}
