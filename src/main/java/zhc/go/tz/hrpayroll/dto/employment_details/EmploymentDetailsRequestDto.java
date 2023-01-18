package zhc.go.tz.hrpayroll.dto.employment_details;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.ZoneEnum;

import java.util.Date;

@Data
public class EmploymentDetailsRequestDto {
    private Long employeeId;
    private Long positionId;
    private ZoneEnum zone;
    private Date employmentDate;
    private Date confirmationDate;
    private Long createdBy;
}
