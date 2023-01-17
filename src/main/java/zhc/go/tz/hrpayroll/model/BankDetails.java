package zhc.go.tz.hrpayroll.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.utils.Auditable;

import javax.persistence.*;
import java.io.Serializable;

@Table(name = "bank_details")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BankDetails  extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bank_details_id_seq")
    @SequenceGenerator(name = "bank_details_id_seq", sequenceName = "BANK_DETAILS_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "bank_details_id")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "employee_id", referencedColumnName = "employee_id")
    @JsonBackReference(value = "employee-salary")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    private Employee employee;

    @ManyToOne(optional = false)
    @JoinColumn(name = "bank_id", referencedColumnName = "bank_id")
    @JsonBackReference(value = "bank-details")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    private Bank bank;

    @Column(name = "account_number")
    private String accountNumber;

}
