package zhc.go.tz.hrpayroll.dto.users;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.UserRoleEnum;
import zhc.go.tz.hrpayroll.enums.ZoneEnum;


import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Data
public class UserRequestDto {
    private String fullname;
    private String email;
    private String employeeNumber;
    private String mobile;
    @Enumerated(EnumType.STRING)
    private UserRoleEnum userRole;
    @Enumerated(EnumType.STRING)
    private ZoneEnum zone;
    private Long createdBy;
}
