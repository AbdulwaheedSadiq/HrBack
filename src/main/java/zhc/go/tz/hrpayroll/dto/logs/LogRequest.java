package zhc.go.tz.hrpayroll.dto.logs;

import lombok.Data;

@Data
public class LogRequest {
    private Long userId;
  
    private String action;
    
    private String host;
}
