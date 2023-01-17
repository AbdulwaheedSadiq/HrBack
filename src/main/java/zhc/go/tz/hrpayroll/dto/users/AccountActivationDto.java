package zhc.go.tz.hrpayroll.dto.users;

import lombok.Data;

@Data
public class AccountActivationDto {
  private String email;
  private String otp;
  private String password;  
}
