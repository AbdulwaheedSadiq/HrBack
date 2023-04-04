package zhc.go.tz.hrpayroll.dto.employee;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.EmployeeStatusEnum;
import zhc.go.tz.hrpayroll.enums.GenderEnum;

@Data
public class EmployeeResponseDto {
    private Long id;
    private String employeeNumber;
    private String fullname;
    private GenderEnum gender;
    private String mobile;
    private String email;
//<<<<<<< HEAD
    private EmployeeStatusEnum employeeStatus;
//=======
    private Boolean isDeclared;
//>>>>>>> db661ae6617b64b0f6af8a393c2cf5064fda0f8d
    private Long createdBy;
}
