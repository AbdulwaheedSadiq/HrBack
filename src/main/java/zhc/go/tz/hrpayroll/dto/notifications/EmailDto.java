package zhc.go.tz.hrpayroll.dto.notifications;

import lombok.Data;

@Data
public class EmailDto {
    private String email;
    private String subject;
    private String body;
}
