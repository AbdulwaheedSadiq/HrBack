package zhc.go.tz.hrpayroll.dto.employee;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.EmployeeStatusEnum;
import zhc.go.tz.hrpayroll.enums.GenderEnum;
import zhc.go.tz.hrpayroll.model.SalaryDetails;

@Data
public class EmployeeResponseDto {
    private Long id;
    private String employeeNumber;
    private String fullname;
    private GenderEnum gender;
    private String mobile;
    private String email;
    private EmployeeStatusEnum employeeStatus;
    private Boolean isDeclared;
    private Long createdBy;
    private SalaryDetails salaryDetails;
}
