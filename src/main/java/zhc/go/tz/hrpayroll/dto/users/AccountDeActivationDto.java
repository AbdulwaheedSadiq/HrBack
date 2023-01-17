package zhc.go.tz.hrpayroll.dto.users;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.UserStatusEnum;


@Data   
public class AccountDeActivationDto {
    private String email;
    private UserStatusEnum userStatus;
    
}
