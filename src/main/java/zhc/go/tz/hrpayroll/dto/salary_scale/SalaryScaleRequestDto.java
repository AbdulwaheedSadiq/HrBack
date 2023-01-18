package zhc.go.tz.hrpayroll.dto.salary_scale;

import lombok.Data;

@Data
public class SalaryScaleRequestDto {
    private String scale;
    private Double amount;
    private Long createdBy;
}
