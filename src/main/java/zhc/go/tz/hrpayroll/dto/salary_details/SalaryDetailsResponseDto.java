package zhc.go.tz.hrpayroll.dto.salary_details;

import lombok.Data;
import zhc.go.tz.hrpayroll.model.Employee;
import zhc.go.tz.hrpayroll.model.SalaryScale;

@Data
public class SalaryDetailsResponseDto {
    private Long id;
    private Employee employee;
    private SalaryScale salaryScale;
    private Boolean isTaxable;
    private Boolean isPensionable;
}
