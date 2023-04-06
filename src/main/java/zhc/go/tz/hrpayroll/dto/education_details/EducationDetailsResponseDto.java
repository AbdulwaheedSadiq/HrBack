package zhc.go.tz.hrpayroll.dto.education_details;

import lombok.Data;
import zhc.go.tz.hrpayroll.enums.EducationLevelEnum;

@Data
public class EducationDetailsResponseDto {
    private Long id;
    private EducationLevelEnum level;
    private String school;
    private String country;
    private Integer startYear;
    private Integer EndYear;
    private String certificate;
    private Boolean isCurrent;
}
