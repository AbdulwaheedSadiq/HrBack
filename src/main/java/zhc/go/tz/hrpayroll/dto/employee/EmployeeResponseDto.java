package zhc.go.tz.hrpayroll.dto.employee;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.GenderEnum;

@Data
public class EmployeeResponseDto {
    private Long id;
    private String employeeNumber;
    private String fullname;
    private GenderEnum gender;
    private String mobile;
    private String email;
    private Boolean isDeclared;
    private Long createdBy;
}
