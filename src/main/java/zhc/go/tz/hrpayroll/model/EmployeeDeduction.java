package zhc.go.tz.hrpayroll.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.utils.Auditable;

import javax.persistence.*;
import java.io.Serializable;


@Table(name = "employee_deductions")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmployeeDeduction extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "employee_deduction_id_seq")
    @SequenceGenerator(name = "employee_deduction_id_seq", sequenceName = "EMPLOYEE_DEDUCTION_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "employee_deduction_id")
    private Long id;


    @ManyToOne(optional = false)
    @JoinColumn(name = "employee_id", referencedColumnName = "employee_id")
    @JsonBackReference(value = "employee-deductions")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    private Employee employee;


    @ManyToOne(optional = false)
    @JoinColumn(name = "deduction_id", referencedColumnName = "deduction_id")
    @JsonBackReference(value = "employee-deduction")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    private Deduction deduction;

//    @Column(name = "amount", nullable = false)
//    private Double amount;
}
