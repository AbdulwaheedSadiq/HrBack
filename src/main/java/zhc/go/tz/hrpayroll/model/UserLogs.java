package zhc.go.tz.hrpayroll.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;

@Table(name = "logs")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserLogs {
  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "log_id_seq")
  @SequenceGenerator(name = "log_id_seq", sequenceName = "LOG_ID_SEQ", initialValue = 1, allocationSize = 1)
  @Column(name = "log_id")
  private Long id;
  
  @Column(name = "user_id", nullable = false)
  private Long userId;
  
  @Column(name = "action", nullable = false, columnDefinition = "TEXT")
  private String action;
  
  @Column(name = "created_date", nullable = false)
  private LocalDate createdDate;

  @Column(name = "created_time", nullable = true)
  private String createdTime;
  
  @Column(name = "host", nullable = true)
  private String host;
}