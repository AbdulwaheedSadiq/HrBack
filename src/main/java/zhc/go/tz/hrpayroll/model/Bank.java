package zhc.go.tz.hrpayroll.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import zhc.go.tz.hrpayroll.utils.Auditable;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Table(name = "banks")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Bank extends Auditable<Long> implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "bank_id_seq")
    @SequenceGenerator(name = "bank_id_seq", sequenceName = "BANK_ID_SEQ", initialValue = 1, allocationSize = 1)
    @Column(name = "bank_id")
    private Long id;

    @Column(name = "bank_name", nullable = false)
    private String bankName;

    @Column(name = "short_name", nullable = false)
    private String shortName;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,mappedBy = "bank")
    @JsonManagedReference(value = "bank-details")
    @EqualsAndHashCode.Exclude
    @lombok.ToString.Exclude
    @JsonIgnore
    private List<BankDetails> bankDetails;
}
