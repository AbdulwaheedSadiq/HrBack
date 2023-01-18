package zhc.go.tz.hrpayroll.dto.employee_allowance;

import lombok.Data;

@Data
public class EmployeeAllowanceRequestDto {
    private Long employeeId;
    private Long allowanceId;
    private Double amount;
    private Long createdBy;
}
