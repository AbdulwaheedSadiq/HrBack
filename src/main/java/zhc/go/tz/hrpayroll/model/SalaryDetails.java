package zhc.go.tz.hrpayroll.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.utils.Auditable;

import javax.persistence.*;
import java.io.Serializable;

@Table(name = "salary_details")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SalaryDetails extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "salary_details_id_seq")
    @SequenceGenerator(name = "salary_details_id_seq", sequenceName = "SALARY_DETAILS_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "salary_details_id")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "salary_scale_id", referencedColumnName = "salary_scale_id")
    @JsonBackReference(value = "salary-scale")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    private SalaryScale salaryScale;

    @Column(name = "is_taxable")
    private Boolean isTaxable;

    @Column(name = "is_pensionable")
    private Boolean isPensionable;

    @ManyToOne(optional = false)
    @JoinColumn(name = "employee_id", referencedColumnName = "employee_id")
    @JsonBackReference(value = "employee-salary")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    private Employee employee;

}
