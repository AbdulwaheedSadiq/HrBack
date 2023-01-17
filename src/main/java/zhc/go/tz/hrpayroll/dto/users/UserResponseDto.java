package zhc.go.tz.hrpayroll.dto.users;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.UserRoleEnum;
import zhc.go.tz.hrpayroll.enums.UserStatusEnum;
import zhc.go.tz.hrpayroll.enums.ZoneEnum;


import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Data
public class UserResponseDto {
    private Long id;
    private String fullname;
    private String email;
    private String employeeNumber;
    private String mobile;
    @Enumerated(EnumType.STRING)
    private UserRoleEnum userRole;
    @Enumerated(EnumType.STRING)
    private ZoneEnum zone;
    @Enumerated(EnumType.STRING)
    private UserStatusEnum userStatus;
    private String otp;
}
