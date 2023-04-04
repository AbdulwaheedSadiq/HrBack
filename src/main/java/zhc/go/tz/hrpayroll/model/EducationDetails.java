package zhc.go.tz.hrpayroll.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.enums.EducationLevelEnum;
import zhc.go.tz.hrpayroll.utils.Auditable;

import javax.persistence.*;
import java.io.Serializable;


@Table(name = "education_details")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class EducationDetails extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "education_details_id_seq")
    @SequenceGenerator(name = "education_details_id_seq", sequenceName = "EDUCATION_DETAILS_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "education_details_id")
    private Long id;

    @Column(name = "level", nullable = false)
    @Enumerated(EnumType.STRING)
    private EducationLevelEnum level;

    @Column(name = "school", nullable = false)
    private String school;

    @Column(name = "country", nullable = false)
    private String country;

    @Column(name = "start_year", nullable = false)
    private Integer startYear;

    @Column(name = "end_year", nullable = false)
    private Integer endYear;

    @Column(name = "certificate", nullable = false,columnDefinition = "TEXT")
    private String certificate;

    @Column(name = "is_current")
    private Boolean isCurrent;

    @ManyToOne(optional = false)
    @JoinColumn(name = "employee_id", referencedColumnName = "employee_id")
    @JsonBackReference(value = "employee-education")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    private Employee employee;
}
