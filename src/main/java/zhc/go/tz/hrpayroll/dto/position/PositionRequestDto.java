package zhc.go.tz.hrpayroll.dto.position;

import lombok.Data;

@Data
public class PositionRequestDto {
    private Long id;
    private String positionName;
    private Long createdBy;
}
