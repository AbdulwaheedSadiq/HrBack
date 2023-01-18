package zhc.go.tz.hrpayroll.dto.logs;

import lombok.Data;

import java.time.LocalDate;

@Data
public class LogResponse {
    private Long id;
  
  private Long userId;
  
  private String action;
  
  private LocalDate createdDate;

  private String createdTime;
  
  private String host;
}
