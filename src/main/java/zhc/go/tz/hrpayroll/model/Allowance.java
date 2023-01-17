package zhc.go.tz.hrpayroll.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.enums.AllowanceTypeEnum;
import zhc.go.tz.hrpayroll.enums.ZoneEnum;
import zhc.go.tz.hrpayroll.utils.Auditable;

import javax.persistence.*;
import java.io.Serializable;

@Table(name = "allowances")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Allowance extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "allowance_id_seq")
    @SequenceGenerator(name = "allowance_id_seq", sequenceName = "EMPLOYEE_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "allowance_id")
    private Long id;

    @Column(name = "allowance_name", nullable = false)
    private String allowanceName;

    @Column(name = "allowance_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private AllowanceTypeEnum type;

    @Column(name = "amount", nullable = false)
    private Double amount;

}
