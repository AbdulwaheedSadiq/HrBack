package zhc.go.tz.hrpayroll.dto.notifications;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SmsResponseDto {
    private String error;
    private int statusCode;
    private String statusMessage;
    @JsonIgnore
    private String data;
}
