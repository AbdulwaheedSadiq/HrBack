package zhc.go.tz.hrpayroll.dto.employment_details;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.ZoneEnum;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.Position;

import java.util.Date;

@Data
public class EmploymentDetailsResponseDto {
    private Long id;
    private Employee employee;
    private Position position;
    private ZoneEnum zone;
    private Date employmentDate;
    private Date confirmationDate;
}
