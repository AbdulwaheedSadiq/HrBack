package zhc.go.tz.hrpayroll.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.enums.AllowanceTypeEnum;
import zhc.go.tz.hrpayroll.utils.Auditable;

import javax.persistence.*;
import java.io.Serializable;

@Table(name = "deductions")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Deduction extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "deduction_id_seq")
    @SequenceGenerator(name = "deduction_id_seq", sequenceName = "DEDUCTION_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "deduction_id")
    private Long id;

    @Column(name = "deduction_name", nullable = false)
    private String deductionName;

    @Column(name = "deduction_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private AllowanceTypeEnum type;

    @Column(name = "amount", nullable = false)
    private Double amount;
}
