package zhc.go.tz.hrpayroll.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.utils.Auditable;
import javax.persistence.*;
import java.io.Serializable;

@Table(name = "employee_allowances")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmployeeAllowance extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "employee_allowance_id_seq")
    @SequenceGenerator(name = "employee_allowance_id_seq", sequenceName = "EMPLOYEE_ALLOWANCE_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "employee_allowance_id")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "employee_id", referencedColumnName = "employee_id")
    @JsonBackReference(value = "employee-allowances")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    private Employee employee;


    @ManyToOne(optional = false)
    @JoinColumn(name = "allowance_id", referencedColumnName = "allowance_id")
    @JsonBackReference(value = "employee-allowance")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    private Allowance allowance;

    @Column(name = "amount", nullable = false)
    private Double amount;


}
