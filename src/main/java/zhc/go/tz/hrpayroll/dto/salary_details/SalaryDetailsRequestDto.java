package zhc.go.tz.hrpayroll.dto.salary_details;

import lombok.Data;
import zhc.go.tz.hrpayroll.model.SalaryScale;

@Data
public class SalaryDetailsRequestDto {
    private Long salaryScaleId;
    private Long employeeId;
    private Boolean isTaxable;
    private Boolean isPensionable;
    private Long createdBy;
}
