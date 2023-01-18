package zhc.go.tz.hrpayroll.dto.employee_deduction;

import lombok.Data;

@Data
public class EmployeeDeductionRequestDto {
    private Long employeeId;
    private Long deductionId;
    private Double amount;
    private Long createdBy;
}
